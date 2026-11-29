# Build report

**Result: no APK was produced. No APK is included in this archive.**

This is not a failure that was hidden or worked around. The source tree is complete and rebuildable, but the environment this rebrand was prepared in cannot build an Android application, for four independent reasons, each of which alone is fatal. Everything below was observed, not assumed; where a command failed, its actual error is quoted.

## 1. Environment as found

| Item | State |
| --- | --- |
| OS | Debian 12 (bookworm), x86_64 |
| CPU / RAM | 2 vCPU / **2 GB** |
| `java`, `javac` | **absent** |
| `gradle` | **absent** |
| Android SDK (`ANDROID_HOME`, `ANDROID_SDK_ROOT`) | **empty** |
| `cargo`, `rustc` | **absent** |
| `cmake`, `clang` | **absent** |
| `git`, `gh` | present |

What the project requires, from `gradle.properties`, `gradle/wrapper/gradle-wrapper.properties`, `app/build.gradle.kts` and `gradle/libs.versions.toml`:

- JDK 17+, Gradle 9.3.0, AGP 8.13.2, Kotlin 2.3.21
- `compileSdk = 37`, `targetSdk = 35`, `minSdk = 26`
- NDK `28.2.13676358`, CMake (Bungee), Rust + `cargo-ndk` (the playback core)
- `org.gradle.jvmargs=-Xmx6144m` — a 6 GB heap, "4g was enough to build but left R8 and the Kotlin compiler collecting garbage for a good part of their run"

## 2. What was installed, and what worked

The toolchain was assembled from scratch to get as far as the environment allows:

| Step | Result |
| --- | --- |
| Temurin JDK 17.0.21.1+2 from `api.adoptium.net` (185 MB) | **worked** — `java -version` reports `17.0.21.1+2` |
| Gradle 9.3.0 via `./gradlew` from `services.gradle.org` | **worked** — `./gradlew --version` reports Gradle 9.3.0, Launcher JVM 17.0.21.1, Kotlin 2.2.21 |
| Android `commandlinetools` 19.0 from `dl.google.com` | **worked** |
| `sdkmanager "platform-tools" "platforms;android-36" "build-tools;37.0.0"` | **worked** |
| JVM trust of the sandbox's TLS-inspecting proxy (imported `vault-egress-ca.crt` into the JDK truststore) | **worked** — without this every JVM HTTPS request failed with `unable to find valid certification path to requested target` |

So JDK, Gradle and a partial Android SDK were available. The build still could not proceed.

## 3. The four blockers

### 3.1 `compileSdk = 37` has no published platform

```
$ sdkmanager --list | grep -E "^  platforms;android-[0-9]+ "
  platforms;android-33 …
  platforms;android-34 …
  platforms;android-35 …
  platforms;android-36 …
```

The highest platform the reachable SDK repository offers is **android-36**. `app/build.gradle.kts` asks for `compileSdk = 37`, which the Android Gradle Plugin cannot substitute with an older platform. `build-tools;37.0.0` is published and was installed; the platform is not.

### 3.2 The network policy refuses `jitpack.io`

Two dependencies are published **only** on jitpack.io (`settings.gradle.kts` pins it for exactly these two groups):

- `com.github.TeamNewPipe:NewPipeExtractor:v0.26.4` — the YouTube Music catalogue and stream extraction
- `com.github.MetrolistGroup:MetrolistExtractor` — used by the vendored `innertube/` module

```
$ curl -o /dev/null -w "%{http_code}" https://jitpack.io/com/github/TeamNewPipe/NewPipeExtractor/v0.26.4/NewPipeExtractor-v0.26.4.pom
502      # "sandbox network policy refused this request: jitpack.io is not on the egress allowlist"

$ curl -o /dev/null -w "%{http_code}" https://repo1.maven.org/maven2/...   → 200
$ curl -o /dev/null -w "%{http_code}" https://dl.google.com/dl/android/maven2/...  → 200
```

Maven Central and Google's Maven are reachable; jitpack is not, and the policy says repeating the request or changing the client gets the same refusal. Without those two artefacts the app module cannot resolve its compile classpath, so no Kotlin compilation and no APK, even with a perfect SDK.

### 3.3 Memory: 2 GB against a 6 GB build

The project asks Gradle for `-Xmx6144m`. The daemon refuses to start:

```
Error occurred during initialization of VM
Could not reserve enough space for 6291456KB object heap
```

With the heap lowered to 1.5 GB, the same refusal at the smaller size:

```
Could not reserve enough space for 1572864KB object heap
```

In a scratch copy (not the delivered tree) `gradle.properties` was lowered to `-Xmx900m`, `MaxMetaspaceSize=384m`, `kotlin.daemon.jvm.options=-Xmx700m`, parallel and configuration cache off. Gradle then started and reached:

```
Starting Build
Generating Gradle API jar: …/generated-gradle-jars/gradle-api-9.3.0.jar
```

and did not get past it within the 300-second limit a single command is allowed here — three attempts, with the dependency cache still at 11 KB, i.e. not one artefact downloaded. A full first build of this project (AGP + Compose + Kotlin + R8) is a multi-gigabyte, many-minute job on a normal workstation; it is not a job for 2 GB of RAM and 2 slow cores.

### 3.4 No Rust toolchain, and no way to install one

The playback engine is a Rust cdylib built by Gradle through `cargo-ndk`, and Bungee is built with CMake:

```
$ cargo --version      → command not found
$ cmake --version      → command not found
$ clang --version      → command not found
```

`static.rust-lang.org` (where `rustup` fetches toolchains) is **not on the egress allowlist**, so the toolchain cannot be installed here either. `crates.io` is reachable, which is not enough without a compiler.

## 4. What was verified instead

Since nothing could be compiled, the rebrand was verified structurally — full table in [REBRANDING_AUDIT.md §6](REBRANDING_AUDIT.md#6-how-this-was-verified). In summary:

- no `dev.lelonio` / `lelonio/square` references remain outside deliberate attribution
- 84 of 84 JNI symbols renamed in `native/src/ffi.rs`, 0 left
- native library name `lumacore` consistent in Cargo, `loadLibrary` and Gradle
- package declarations match the new directory layout in all three source sets
- the hand-edited `SettingsScreen.kt` is brace- and paren-balanced, exactly as balanced as the upstream file
- new and edited vector drawables parse as XML
- every renamed widget resource is referenced by its new name in the manifest
- manifest class names, theme and `@string/app_name` all resolve to symbols that exist

What this does **not** establish: that the project compiles. A Kotlin symbol error, an unused import that is actually used, or a Compose API mismatch would not be caught by any of the above.

## 5. How to produce the APKs

On any machine that meets the requirements in [docs/BUILDING.md](docs/BUILDING.md):

```bash
git clone https://github.com/sufiyan-sabeel/luma.git && cd luma
./gradlew :app:assembleDebug                      # Luma-debug.apk, arm64-v8a
./gradlew :app:assembleRelease -Pluma.allAbis=true  # per-ABI + universal, signed if keystore.properties exists
```

Or push a tag: `.github/workflows/release.yml` builds all ABIs on a GitHub runner, signs with the keystore from the repository secrets, and attaches `luma-<version>-<abi>.apk` to the release. That workflow is the supported path to a distributed binary.

If the first build does fail, the likely candidates are all in the same small set of files this rebrand touched: an import left pointing at `dev.lelonio.square`, a `Square*` class name that the rename missed in a file type not covered by the sweep (`.java`, a Gradle script, a resource XML), or the new `ActionRow`/`stringResource` calls in `SettingsScreen.kt`.

## 6. Signing status

No keystore was created and none is included. The rules that would have applied, and that the delivered project respects:

- a dedicated Luma key, never upstream's, never the debug key
- no private key, password or `keystore.properties` in this archive or in the repository
- `docs/BUILDING.md` §5 and `docs/RELEASE.md` describe how the owner creates, uses and backs one up

Any APK built without `keystore.properties` is signed with the debug key, which is public and identical on every machine. That is fine for testing on your own phone and must never be distributed.
