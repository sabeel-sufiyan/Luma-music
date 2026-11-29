# Development

This page is for working on the code. For toolchain installation and build commands, read [BUILDING.md](BUILDING.md). For how the pieces fit together, read [ARCHITECTURE.md](ARCHITECTURE.md).

## Open the project

Open `source/` in Android Studio, not the repository root. The root is documentation and distribution; the Gradle build starts at `source/settings.gradle.kts`.

Modules:

| Module | Role |
| --- | --- |
| `:app` | The application: Compose UI, playback service, backends, downloads, widgets, updater, settings. |
| `:innertube` | A Kotlin port of InnerTube used for the signed-in YouTube Music library. |
| `:native` | Not a Gradle module. A Cargo crate compiled by the `cargoBuild` task and placed in `app/src/main/jniLibs`. |
| `soloist` | Native runtime files for the optional Spotify Soloist engine; no Gradle build of its own. |

## Build and test loop

```bash
cd source
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
```

For UI work where debug performance is misleading, use the `dev` variant:

```bash
./gradlew :app:assembleDev
```

`dev` is release-shaped without R8: ART optimisations are on, Compose debug instrumentation is off, and `VERBOSE_LOG` and `GLASS_FLAGS` are enabled. Verify shipping changes on `release`, because R8 is the only build that exposes missing keep rules.

There is no separate Cargo build step. Gradle invokes `cargo-ndk` through `cargoBuild` and writes the `.so` files into `app/src/main/jniLibs`. If you change `source/native`, rebuild through Gradle so the ABI list, API level, and NDK path stay correct.

## Where code lives

```text
source/app/src/main/java/com/umaiz/luma/
├── auth/          Encrypted token storage
├── backend/       Backend abstraction and provider implementations
│   ├── lyrics/    Lyrics providers, matching, and the Spicy Lyrics port
│   ├── spotify/   Spotify Web API and catalogue
│   └── youtube/   YouTube Music, playback, account, SponsorBlock
├── data/          Stores, preferences, models, local library
├── diagnostics/   Local reports and the Widevine probe
├── download/      Download service and store
├── nativecore/    JNI bridge to the Rust core
├── playback/      Playback service, engines, queue, effects, Web Playback
│   ├── soloist/   Soloist runtime, audio bridge, engine
│   └── websdk/    Spotify Web Playback SDK bridge
├── ui/            Compose screens, components, glass, theme, widgets
├── update/        GitHub release updater and install service
└── widget/        Home-screen widget providers
```

`source/app/src/test` contains JVM unit tests for queue behaviour, smart shuffle, lyrics matching, followed releases, local library matching, updater version parsing, and glass shader sources. Add a test there when changing pure logic; playback and UI behaviour need a device.

## Conventions

- **Backend seam.** Catalogue reads and the player come from `MusicBackend`. Do not call Spotify or YouTube APIs directly from a composable or a view model unless the existing code does so for a specific reason.
- **Event-driven state.** The native Spotify engine reports only state confirmed by events. Do not replace that with optimistic timers; the seek bar and queue depend on it.
- **Strings.** User-facing text goes in `source/app/src/main/res/values/strings.xml` and its translations. Do not hard-code English in composables.
- **Preferences.** Settings stores use `SharedPreferences` or a small store class. When renaming a store or key, consider migration; a rename without migration silently resets a user's setting.
- **Licences.** New dependencies must be compatible with GPL-3.0-or-later. Update [THIRD_PARTY_NOTICES.md](../THIRD_PARTY_NOTICES.md) and `LICENSES/` when adding one.
- **No telemetry.** Do not add analytics, crash-reporting SDKs, advertising, or remote configuration. This is a project invariant.
- **Attribution.** Keep upstream copyright headers and third-party notices intact.

## Native core

`source/native` is a Rust crate with a JNI surface:

- `src/ffi.rs` — JNI entry points named `Java_com_umaiz_luma_*`.
- `src/engine.rs`, `catalog.rs`, `downloads.rs`, `remote.rs`, `pathfinder.rs`, `dj.rs`, `events.rs`, `sink.rs` — the engine and its data paths.
- `vendor/` — patched copies of librespot crates compiled from source.

The native library is named `lumacore`. Changes here can break playback silently, and a JNI signature mismatch can crash at load time. Build through Gradle, run on a real ARM device, and test Spotify playback, queue changes, and downloads rather than only app startup.

## Web Playback SDK

The optional fallback spans:

- `playback/websdk/WebSdkEngine.kt`
- `app/src/main/assets/websdk/player.html`
- the Media3 adapter that feeds the Web SDK audio into the player

It is used only when the native engine reports an account-level audio-key refusal. The SDK's own state machine is authoritative; do not assume that a UI command succeeded until the SDK reports it. See [WEB_PLAYBACK_SDK.md](WEB_PLAYBACK_SDK.md).

## Soloist

`playback/soloist` runs Spotify's official Linux arm64 player under a patched Debian glibc, with a small libpulse shim feeding Luma's audio output. It is optional, ARM64-only, and downloaded at runtime by the user. librespot remains the fallback and the download path.

This is the most fragile part of the app: it depends on Spotify's binary, Android's seccomp policy, and the native library packaging. Changes need a real device and a Spotify account. The design notes are in `source/soloist/README.md`.

## Debugging

Useful log tags:

- `LumaPlayer` — native Spotify engine and Connect.
- `LumaWebSdk` — Web Playback bridge.
- `LumaSponsorBlock` — YouTube segment skipping.
- `LumaReport` — report generation.
- `SoloistRuntime`, `SoloistAudio` — Soloist setup and audio.

```bash
adb logcat -s LumaPlayer LumaWebSdk LumaSponsorBlock LumaReport
```

For a user-facing report, **Settings → About → Save a report** writes a redacted file with recent crashes and logs. Read it before sharing; it can still contain account display names.

The `dev` build exposes glass flags through a debug intent, used to compare rendering paths without a rebuild. See `LumaApplication` for the extras it accepts.

## Translations

Translations live in `source/app/src/main/res/values-<language>/strings.xml`. The app ships 13 languages plus the system default. When adding or changing a string:

- Keep format specifiers and placeholders identical.
- Do not translate product names or provider names.
- Keep markup such as emphasis tags balanced.
- Update every language you can, and leave the rest to translators rather than inserting machine output without review.

## Tests and verification

Before a pull request:

```bash
cd source
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
```

Then, on a device:

- Play a track from each backend you touched.
- Change queue, shuffle, and repeat.
- Open and close the player, and rotate if the change is layout-related.
- Background the app and use the notification controls.
- If you touched downloads, download a track, play it offline, and delete it.
- If you touched the updater, check the version comparison and the install permission path.

State in the pull request what you tested and what you could not. "Not tested on a device" is acceptable when stated; a false claim is not.

## Repository checks

```bash
python3 scripts/check_docs.py
```

This validates relative links and issue-form YAML. The documentation workflow runs it on pushes and pull requests.

## Pull requests

Read [CONTRIBUTING.md](../CONTRIBUTING.md) for commit style, scope, and the licence confirmation. Security issues must follow [SECURITY.md](../SECURITY.md).
