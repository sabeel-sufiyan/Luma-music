# Building Luma

Everything needed to go from a clean clone to an installable APK.

## 1. Toolchain

| Tool | Version | Notes |
| --- | --- | --- |
| JDK | 17 or newer | 17 is what the project is developed against; 21 works |
| Android SDK | platform 37, build-tools 37.0.0 | `compileSdk = 37` |
| Android NDK | 28.2.13676358 | must match `ndkVersionForCargo` in `app/build.gradle.kts` |
| Rust | stable | `rustup target add aarch64-linux-android` |
| cargo-ndk | 3.x | `cargo install cargo-ndk` |
| CMake | shipped with the NDK | used for Bungee |
| Gradle | 9.3.0 | provided by `./gradlew`, do not install separately |

Install the SDK pieces with the command-line tools:

```bash
sdkmanager "platforms;android-37" "build-tools;37.0.0" "ndk;28.2.13676358" "platform-tools"
```

Point the build at it, either with `ANDROID_HOME` or with a `local.properties` beside `settings.gradle.kts`:

```properties
sdk.dir=/path/to/android-sdk
```

## 2. Dependency sources

`settings.gradle.kts` pins three repositories and nothing else:

- `google()` — AndroidX and the Android Gradle Plugin
- `mavenCentral()`
- `jitpack.io` — **only** for `com.github.TeamNewPipe:NewPipeExtractor` and `com.github.MetrolistGroup:*`

If a build fails with "Could not resolve com.github.TeamNewPipe:NewPipeExtractor", the machine cannot reach jitpack.io. That is a network problem, not a project problem: check the proxy, the firewall, or a mirror.

## 3. Build

```bash
git clone https://github.com/sufiyan-sabeel/luma.git
cd luma

# arm64-v8a only: what every phone from the last decade needs
./gradlew :app:assembleDebug

# every ABI plus a universal APK, which is what CI produces
./gradlew :app:assembleRelease -Pluma.allAbis=true
```

Outputs:

```
app/build/outputs/apk/debug/app-debug.apk
app/build/outputs/apk/release/app-arm64-v8a-release.apk
app/build/outputs/apk/release/app-armeabi-v7a-release.apk
app/build/outputs/apk/release/app-universal-release.apk
```

The Rust core is compiled by Gradle through `cargo-ndk`; there is no separate `cargo build` step. The first build therefore takes several minutes longer than later ones.

## 4. Memory

`gradle.properties` asks for a 6 GB heap:

```properties
org.gradle.jvmargs=-Xmx6144m
```

That is what the Kotlin compiler and R8 need for this codebase. On a machine with less RAM, either raise the machine's memory or lower the heap and expect a slower, more GC-bound build — 2 GB is not enough to finish a release build at all.

## 5. Release signing

Release builds are signed with a keystore described by `keystore.properties` beside `settings.gradle.kts`:

```properties
storeFile=/absolute/path/to/luma-release.jks
storePassword=…
keyAlias=luma
keyPassword=…
```

Neither the keystore nor this file is committed. When the file is absent, the release build falls back to the debug key — fine for testing, never for distribution, because every machine's debug key is the same well-known key.

To create a new key (do this once, then back it up somewhere you will still have in five years):

```bash
keytool -genkeypair -v -keystore luma-release.jks -alias luma \
        -keyalg RSA -keysize 4096 -validity 10000
```

Losing this key means you cannot ship an update to an installed copy: Android refuses an APK signed by a different key with the same application ID.

## 6. Checks before you ship

```bash
./gradlew :app:lintRelease          # lint, including unused resources
./gradlew :app:testDebugUnitTest    # JVM unit tests
./gradlew :app:assembleRelease -Pluma.allAbis=true
```

Then, on a device or emulator:

```bash
adb install -r app/build/outputs/apk/release/app-arm64-v8a-release.apk
adb shell am start -n com.umaiz.luma/.ui.MainActivity
```

Things worth a look after a rebranding change like this one: the launcher shows **Luma** with the wave icon; Settings → About shows the developer card and both buttons open the right pages; the media notification's small icon is the wave and not a blank square; the home-screen widget renders at each size.
