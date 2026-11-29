# Building Luma Music

The Android project lives in `source/`. The repository root holds documentation and distribution files and is not a Gradle project.

## Toolchain

| Component | Version | Notes |
| --- | --- | --- |
| JDK | 17 or newer | CI uses Temurin 21. The Kotlin and Java targets are 17. |
| Gradle | 9.3.0 | Use the wrapper; do not install a global Gradle. |
| Android Gradle Plugin | 8.13.2 | Declared in `source/gradle/libs.versions.toml`. |
| Kotlin | 2.3.21 | Declared in the same version catalogue. |
| Android SDK platform | `platforms;android-37.0` | `compileSdk = 37`. |
| Build Tools | 36.0.0 | Used by CI for `apksigner`. |
| NDK | 28.2.13676358 | Required by both AGP and the Rust cross-build. |
| CMake | 3.22.1 | Builds the Bungee wrapper. |
| Rust | stable | With `aarch64-linux-android` and `armv7-linux-androideabi`. |
| cargo-ndk | 4.1.2 | Installed with `cargo install`. |
| Gradle heap | 6 GB | `org.gradle.jvmargs=-Xmx6144m` in `gradle.properties`. |

The app's `compileSdk` is 37 and `targetSdk` is 35. The version name and code are defined in `source/app/build.gradle.kts`; do not hard-code them in scripts.

## Install the toolchain

### Android SDK

Install Android Studio, or the command-line tools. Then install the packages CI uses:

```bash
sdkmanager --install \
  "platforms;android-37.0" \
  "build-tools;36.0.0" \
  "ndk;28.2.13676358" \
  "cmake;3.22.1"
```

Accept the licences:

```bash
sdkmanager --licenses
```

Point Gradle at the SDK with `ANDROID_HOME`, or with `sdk.dir` in `source/local.properties`. `local.properties` is machine-specific and must not be committed.

### Rust

```bash
rustup toolchain install stable --profile minimal \
  --target aarch64-linux-android \
  --target armv7-linux-androideabi
rustup default stable
cargo install cargo-ndk --version 4.1.2 --locked
```

The build script looks for the rustup `cargo` at `~/.cargo/bin/cargo`. If you use a different installation, make sure the rustup toolchain is first on `PATH`; a system or Homebrew Rust without the Android targets produces misleading dependency errors.

## Build

From `source/`:

```bash
./gradlew :app:assembleDebug
```

The debug APK is written to `source/app/build/outputs/apk/debug/`. The default build targets `arm64-v8a` only.

### Build variants

| Variant | Command | Purpose |
| --- | --- | --- |
| `debug` | `./gradlew :app:assembleDebug` | Development, debuggable, no shrinking. |
| `dev` | `./gradlew :app:assembleDev` | Release-shaped without R8; faster than `release`, closer to real performance than `debug`. |
| `release` | `./gradlew :app:assembleRelease` | Minified and resource-shrunk; requires signing for distribution. |

`dev` is the variant to use when measuring scrolling or animation. `debug` turns off ART optimisations and keeps Compose's debug instrumentation, so it is not representative of release performance. Always verify a shipping change on `release` as well: R8 is what exposes missing keep rules for reflection, Retrofit, and serialization.

### ABIs and the universal APK

A local build produces one APK per configured ABI. By default that is `arm64-v8a` only. To build ARM64 and 32-bit ARM plus a universal APK:

```bash
./gradlew :app:assembleRelease -Pluma.allAbis=true
```

The release workflow passes this flag, producing:

- `app-arm64-v8a-release.apk`
- `app-armeabi-v7a-release.apk`
- `app-universal-release.apk`

The release process publishes the arm64 and universal APKs; the separate 32-bit APK is an intermediate artifact. x86 and x86_64 are not part of the release ABI list, though the build script has a mapping for `x86_64` if you add it locally for an emulator.

The Rust core and Bungee are compiled by Gradle. The `cargoBuild` task runs `cargo-ndk` and writes the resulting libraries into `source/app/src/main/jniLibs`. Do not run a separate `cargo build`; doing so bypasses the ABI and API-level flags Gradle sets.

## Signing a release

A release build uses `source/keystore.properties` when it exists:

```properties
storeFile=/absolute/path/to/luma-release.jks
storePassword=…
keyAlias=luma
keyPassword=…
```

The `storeFile` may be absolute or relative to `source/`. Never commit the keystore or this file. Without it, the release build falls back to the debug key: it runs, but it cannot update an official install and must not be distributed.

Create a keystore with `keytool` if you are building your own:

```bash
keytool -genkeypair -v \
  -keystore luma-release.jks \
  -alias luma \
  -keyalg RSA -keysize 4096 -validity 10000
```

Keep a backup of the keystore and its passwords. Losing them means you cannot update your own installs; leaking them means someone else can.

## CI

The repository has three workflows:

- **Android CI** runs on pushes and pull requests to `main`: unit tests, debug build, and a debug APK artifact.
- **Android Release** runs on `v*` tags and manual dispatch: validates the tag against `versionName`, checks signing secrets, builds and signs the release APKs, verifies signatures, stages assets and checksums, and publishes the GitHub release.
- **Android Manual Build** runs on manual dispatch with a `debug` or `release` choice. It uploads an artifact but does not publish a release.

The shared `.github/actions/setup` composite action installs the JDK, SDK packages, NDK, CMake, Rust targets, and cargo-ndk. Keep it and the table above in step.

## Common build failures

| Error | Cause and fix |
| --- | --- |
| `NDK 28.2.13676358 not found` | Install the exact NDK with `sdkmanager`; the build checks the path. |
| `unable to find library -laaudio` | The Rust API level is wrong. The Gradle task passes `-P 26`; do not run cargo-ndk manually without it. |
| `requires rustc 1.88` or missing Android target | A non-rustup Rust is first on `PATH`. Put `~/.cargo/bin` first and install the targets. |
| JitPack dependency cannot be resolved | `jitpack.io` is unreachable, or the pinned extractor revision is unavailable. Check the network and the version in `libs.versions.toml`. |
| Out of memory during R8 | Increase the Gradle heap in `source/gradle.properties` and close other builds. |
| `Tag vX does not match versionName Y` | Bump `versionName` in `source/app/build.gradle.kts` before tagging, or tag the matching version. |
| Release installs but cannot update | The installed app is signed with a different key. Uninstall it, which deletes data, then install the new build. |
| Release workflow fails on missing secrets | Set `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, and `ANDROID_KEY_PASSWORD`. See [RELEASE_PROCESS.md](RELEASE_PROCESS.md). |

## Build outputs and generated files

- APKs: `source/app/build/outputs/apk/<variant>/`
- Rust libraries: `source/app/src/main/jniLibs/<abi>/`
- Bungee build output: under `source/app/.cxx/` and the app build directory
- Unit test reports: `source/app/build/reports/tests/`

Build outputs and generated native libraries are not source. Do not commit them. See `.gitignore`.

## Verifying a build

```bash
cd source
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
```

For a release APK:

```bash
"$ANDROID_HOME/build-tools/36.0.0/apksigner" verify \
  app/build/outputs/apk/release/app-arm64-v8a-release.apk
```

Install on a real ARM device when the change touches playback, the native core, glass rendering, or downloads. An emulator cannot exercise the Spotify native engine or realistic GPU behaviour.

## Where to go next

- [DEVELOPMENT.md](DEVELOPMENT.md) — working on the code.
- [ARCHITECTURE.md](ARCHITECTURE.md) — how the pieces fit.
- [RELEASE_PROCESS.md](RELEASE_PROCESS.md) — publishing a version.
- [TROUBLESHOOTING.md](TROUBLESHOOTING.md) — runtime problems.
