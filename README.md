<p align="center">
  <img src="docs/images/luma.png" width="140" alt="Luma Music icon">
</p>

<h1 align="center">Luma Music</h1>

<p align="center"><em>Music, beautifully fluid.</em></p>

<p align="center">
  <a href="https://github.com/sabeel-sufiyan/Luma-music/releases/latest"><img src="https://img.shields.io/github/v/release/sabeel-sufiyan/Luma-music?label=release" alt="Latest release"></a>
  <a href="https://github.com/sabeel-sufiyan/Luma-music/actions/workflows/android-ci.yml"><img src="https://github.com/sabeel-sufiyan/Luma-music/actions/workflows/android-ci.yml/badge.svg?branch=main" alt="Android CI"></a>
  <img src="https://img.shields.io/badge/license-GPL--3.0--or--later-blue" alt="GPL-3.0-or-later">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Kotlin-2.3.21-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin 2.3.21">
</p>

<p align="center">
  <a href="#overview">Overview</a> ·
  <a href="#features">Features</a> ·
  <a href="#screenshots">Screenshots</a> ·
  <a href="#supported-music-providers">Providers</a> ·
  <a href="#installation">Installation</a> ·
  <a href="#build-from-source">Build</a> ·
  <a href="#contributing">Contributing</a>
</p>

![Luma Music social preview](docs/images/social-preview.png)

## Contents

- [Overview](#overview)
- [Features](#features)
- [Screenshots](#screenshots)
- [Supported music providers](#supported-music-providers)
- [Playback capabilities](#playback-capabilities)
- [Liquid Glass interface](#liquid-glass-interface)
- [Themes and customization](#themes-and-customization)
- [Compatibility](#compatibility)
- [Installation](#installation)
- [Download the latest release](#download-the-latest-release)
- [Build from source](#build-from-source)
- [Development setup](#development-setup)
- [Architecture overview](#architecture-overview)
- [Project structure](#project-structure)
- [Configuration](#configuration)
- [Permissions and privacy](#permissions-and-privacy)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)
- [Roadmap](#roadmap)
- [License and third-party attribution](#license-and-third-party-attribution)
- [Developer and support](#developer-and-support)

## Overview

Luma Music is a free, open-source Android music player built around a **Liquid Glass** interface. It plays music from **Spotify Premium**, **YouTube Music**, and **audio files stored on the device**. There is no Luma account, no Luma server, and no funding channel.

Luma Music is a rebranded fork of [Square](https://github.com/Lelonio/Square) by [Lelonio](https://github.com/Lelonio), maintained by **Umaiz Sufiyan**. The upstream playback, library, lyrics, effects, and integration features are preserved. The identity, interface, distribution, and documentation are Luma's own.

- **Platform:** Android 8.0 (API 26) and newer
- **Language and UI:** Kotlin, Jetpack Compose, Material 3, Compose-native Liquid Glass
- **Playback engines:** a vendored Rust/librespot core for Spotify, Media3/ExoPlayer for YouTube Music and local files
- **License:** GPL-3.0-or-later
- **Distribution:** GitHub Releases; the Play Store is not a distribution channel

## Features

### Interface

- Liquid Glass surfaces with real background capture, blur, refraction, chromatic aberration, and shape morphing.
- AMOLED-friendly dark surfaces with translucent glass layers.
- Graceful fallback to a tinted film where the refraction shader is unavailable.
- Home-screen widgets at several sizes, including a themed monochrome form.
- Picture-in-picture support for video playback.
- 13 languages, RTL support, and accessibility labelling throughout.

### Playback

- Spotify Premium playback through a re-implementation of the Spotify protocol, backed by a vendored Rust engine.
- YouTube Music playback through ExoPlayer, with public catalogue and stream extraction.
- Local device library playback through Android's MediaStore.
- Background playback, media notifications, lock-screen controls, Bluetooth and headset controls, and Android Auto media browsing.
- Queue management, shuffle, repeat, smart shuffle, and crossfade.
- Independent speed and pitch control, reverb, karaoke, and effect presets.
- Per-output 10-band equalizer with preamp and built-in or custom presets.
- Sleep timer by duration or end of track.
- Playback history and listening recap.

### Library and discovery

- Albums, artists, playlists, liked songs, downloads, and offline playback.
- New releases from followed artists.
- Search across the supported backends, with search history.
- Per-playlist sorting and a reorderable queue.
- Spotify Connect: Luma appears as a device that other Spotify clients can transfer playback to.
- Spotify Jam links can be opened from a shared link.

### Lyrics

- Synced and unsynced lyrics, karaoke highlighting, translation, pronunciation, and credits.
- Multiple lyrics sources, with a preferred-source setting.
- Local `.lrc` files from a folder you choose.
- Animated lyrics through Spicy Lyrics, or a classic line-by-line view.

## Screenshots

**No application screenshots are currently included in this repository.** The icon and social preview above are the real Luma assets. Device screenshots will be added when they can be captured from a real build; no fabricated interface images are used.

When they are added, they will live in `docs/images/screenshots/` and be referenced from this section.

## Supported music providers

| Provider | Catalogue and search | Playback | Account library | Requirements |
| --- | --- | --- | --- | --- |
| **Spotify** | Yes | Yes | Yes | Spotify Premium for playback, plus your own Spotify developer application Client ID |
| **YouTube Music** | Yes | Yes | Yes, when signed in | A Google account is optional; anonymous search and streams work without one |
| **Local files** | Device library | Yes | Device library | Audio read permission on Android 13+, or storage permission on older versions |

Spotify's free tier can sign in, but Spotify does not stream to a client of this kind without Premium. YouTube Music's public catalogue is read through NewPipeExtractor; the signed-in library uses the vendored `innertube` module. Local files are visible alongside either backend.

## Playback capabilities

| Capability | Spotify (native engine) | YouTube Music | Local files | Spotify Web Playback |
| --- | --- | --- | --- | --- |
| Background playback and media controls | Yes | Yes | Yes | Yes |
| Queue, shuffle, repeat, smart shuffle | Yes | Yes | Yes | Yes, with some limits |
| Crossfade | Yes | Yes | Yes | No |
| Speed, pitch, reverb, karaoke | Yes | Yes | Yes | No |
| Per-output equalizer | Yes | Yes | Yes | No |
| Sleep timer | Yes | Yes | Yes | Yes |
| Offline downloads | Yes | Yes | Device library | No |
| Spotify Connect target | Yes | No | No | Not as an external Connect device |

The optional Spotify Web Playback path uses Spotify's official SDK in a WebView for accounts whose native audio keys are refused. It exposes normal Luma controls but does not provide native PCM effects, crossfade, or offline downloads. See [docs/WEB_PLAYBACK_SDK.md](docs/WEB_PLAYBACK_SDK.md).

## Liquid Glass interface

The interface is built around layered glass rather than flat cards:

- **Real capture:** surfaces record what is behind them and run a shader chain over the recording.
- **Blur and refraction:** a saturation pass, a blur, and a lens that bends the edges.
- **Chromatic aberration:** optional dispersion at the glass edges.
- **Shape morphing:** controls and navigation elements animate between continuous rounded shapes.
- **Performance profiles:** **Performance**, **Balanced**, and **Quality** presets, plus advanced sliders for vibrancy, blur, film opacity, rim highlight, refraction, and tint.
- **AMOLED mode:** true-black pages under the dark theme.

The refraction shader requires Android 13 (API 33). Below that, the library falls back to a translucent film rather than failing. The performance profile is the first setting to try on a device that struggles.

## Themes and customization

- **Theme mode:** system, light, or dark, independent of the phone setting.
- **Pure black:** true-black pages for OLED displays.
- **Artwork accent:** the current cover seeds the accent colour; pages and controls animate to it.
- **Theme Studio:** twelve built-in presets — Luma Light, Luma Dark, AMOLED Black, Lavender Mist, Ocean Blue, Midnight Blue, Forest Green, Sunset, Rose, Graphite, Minimal White and Material Glass — plus a custom theme creator with primary, secondary, accent, background, surface, card, text, secondary text, navigation bar, icon, slider, progress, player-control, selected and unselected colours, colour picker with hexadecimal input, save/rename/duplicate/edit/delete, live preview, export and import.
- **Background Studio:** solid colours, two- and multi-colour gradients, linear and radial gradients, custom direction, user-selected local images, opacity, blur, dimming, overlays, and image positioning and scaling.
- **Liquid Glass:** transparency, blur intensity, surface tint, reflections, border opacity, corner radius, card spacing, navigation bar transparency, depth and animation intensity, with Android API fallbacks.
- **Typography:** the app's typeface or the phone's system font; optional Instrument Serif artist names.
- **Glass Studio:** profiles and per-surface controls for the bottom bar, mini player, and full player.
- **Navigation:** optional folding bottom bar.
- **Equalizer:** 10 bands from 31 Hz to 16 kHz, preamp, built-in presets, and custom presets, stored per audio output.
- **Effects:** speed, pitch, reverb, karaoke, and named effect presets.
- **Covers:** Spotify Canvas or Apple Music animated artwork, when available.
- **Lyrics:** animated or classic style, preferred source, local `.lrc` folder, and optional Spicy Lyrics key.
- **Language:** 13 languages plus the system default.

See [docs/THEMING.md](docs/THEMING.md) and [docs/CUSTOMIZATION.md](docs/CUSTOMIZATION.md) for the full settings map.

## Compatibility

| Requirement | Details |
| --- | --- |
| Android | 8.0 (API 26) or newer; targetSdk 35 |
| CPU architecture | `arm64-v8a` (recommended) or `armeabi-v7a` through the universal APK; x86/x86_64 are not shipped |
| Spotify | Premium account for playback; a free account can sign in but cannot stream |
| Spotify setup | Your own Spotify developer application Client ID; the redirect URI is `http://127.0.0.1:5588/login` |
| YouTube Music | Google account optional; needed for the account's library and uploads |
| Local music | Audio read permission; files must be indexed by Android's MediaStore |
| Notifications | Notification permission on Android 13+ for playback and download notifications |
| Updates | Permission to install unknown apps is required for the in-app updater |
| Spotify Web Playback | WebView with EME/Widevine support; availability depends on the device |

## Installation

1. Download the APK for your device from the [latest release](https://github.com/sabeel-sufiyan/Luma-music/releases/latest).
   - `Luma-v<version>-arm64.apk` — ARM64 devices, which covers most phones from the last decade.
   - `Luma-v<version>-universal.apk` — includes ARM64 and 32-bit ARM libraries; use this if you are unsure.
2. Optionally verify the download against `SHA256SUMS.txt` from the same release.
3. Open the APK. Android may ask you to allow installs from your browser or file manager.
4. Confirm the install and open Luma.
5. Follow the in-app setup for Spotify, YouTube Music, or local files.

The Play Store is not a distribution channel for Luma. Updates are offered by the in-app updater from this repository's GitHub Releases, and Android's installer still asks you to confirm each update.

See [docs/INSTALLATION.md](docs/INSTALLATION.md) for detailed instructions and [docs/GETTING_STARTED.md](docs/GETTING_STARTED.md) for first-run setup.

## Download the latest release

- **Latest release:** <https://github.com/sabeel-sufiyan/Luma-music/releases/latest>
- **All releases:** <https://github.com/sabeel-sufiyan/Luma-music/releases>
- **Update endpoint used by the app:** <https://api.github.com/repos/sabeel-sufiyan/Luma-music/releases/latest>

The current published version is **v1.0.0**. The next release, **v1.1.0**, carries the complete Luma rebranding, the Theme Studio, the Background Studio and the expanded Liquid Glass customization; it is prepared from the `[Unreleased]` work and will be published as `v1.1.0`.

## Build from source

### Requirements

| Requirement | Version |
| --- | --- |
| JDK | 17 or newer (CI uses 21) |
| Gradle | 9.3.0 via the wrapper |
| Android Gradle Plugin | 8.13.2 |
| Kotlin | 2.3.21 |
| compileSdk / targetSdk / minSdk | 37 / 35 / 26 |
| Android SDK platform | `platforms;android-37.0` |
| Build Tools | 36.0.0 (as installed by CI) |
| NDK | 28.2.13676358 |
| Rust | stable, with the `aarch64-linux-android` and `armv7-linux-androideabi` targets |
| cargo-ndk | 4.1.2 (as installed by CI) |
| CMake | 3.22.1 |
| Gradle heap | 6 GB (`org.gradle.jvmargs=-Xmx6144m`) |

Two dependencies are published only on JitPack: `com.github.TeamNewPipe:NewPipeExtractor` and `com.github.MetrolistGroup:MetrolistExtractor`. A build machine must be able to reach `jitpack.io`.

### Commands

```bash
git clone https://github.com/sabeel-sufiyan/Luma-music.git
cd Luma-music/source
./gradlew :app:assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/`. The default build targets `arm64-v8a`.

```bash
./gradlew :app:assembleRelease -Pluma.allAbis=true
```

A release build needs a keystore; see [docs/BUILDING.md](docs/BUILDING.md). Without `keystore.properties`, the release build falls back to the debug key, which is suitable for testing but never for distribution.

The Rust core and Bungee are built by Gradle through `cargo-ndk` and CMake. There is no separate `cargo build` step.

## Development setup

1. Install Android Studio or the command-line SDK with platform 37, Build Tools 36.0.0, NDK 28.2.13676358, CMake 3.22.1, and a JDK.
2. Install Rust and the Android targets, then install `cargo-ndk`:

   ```bash
   rustup target add aarch64-linux-android armv7-linux-androideabi
   cargo install cargo-ndk --version 4.1.2 --locked
   ```

3. Open the `source/` directory as the Gradle project, or build from the command line.
4. Run the JVM unit tests:

   ```bash
   ./gradlew :app:testDebugUnitTest
   ```

The project has a `dev` build type for local testing without R8:

```bash
./gradlew :app:assembleDev
```

See [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md) for module layout, the JNI and Web SDK couplings that are easy to break, and debugging notes. See [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request.

## Architecture overview

```text
Compose UI
    │
    ├── MediaController ──► MediaSession ──► notification, lock screen, Bluetooth, Android Auto
    │
    └── PlaybackService (foreground service)
            │
            ├── MusicBackend (selected once, swapped on change)
            │     ├── SpotifyBackend ──► LibrespotPlayer ──► native Rust core (JNI)
            │     │                        └── Spotify Web API for search, top tracks, devices, playlist edits
            │     └── YouTubeBackend ──► ExoPlayer
            │                            ├── NewPipeExtractor (public search, streams)
            │                            └── innertube module (signed-in library)
            │
            └── Local files ──► MediaStore / ExoPlayer

Optional Spotify Web Playback fallback ──► official Spotify SDK in a WebView ──► Media3 adapter
```

`MusicBackend` is the seam between the UI and the services: every catalogue read and the player itself come from it. The native Spotify engine reports only state confirmed by events, which keeps the seek bar aligned with the audio. The Web Playback fallback is used only when the native engine reports an account-level audio-key refusal.

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) for the full description.

## Project structure

```text
.
├── .github/                 CI, release workflows, issue forms, PR template
├── docs/                    User and developer documentation, images
├── LICENSES/                Full licence texts for the project and dependencies
├── scripts/                 Repository maintenance and documentation checks
├── source/                  The Android application and its Gradle modules
│   ├── app/                 Compose UI, playback service, backends, downloads, widgets
│   ├── innertube/           Signed-in YouTube Music library module
│   ├── native/              Vendored librespot and the Rust JNI core
│   ├── soloist/             Soloist runtime notes and native libraries
│   ├── fastlane/            Store metadata
│   └── gradle/              Version catalogue and wrapper
├── AUTHORS.md
├── CHANGELOG.md
├── CODE_OF_CONDUCT.md
├── CONTRIBUTING.md
├── FAQ.md
├── LICENSE
├── NOTICE.md
├── PRIVACY.md
├── README.md
├── ROADMAP.md
├── SECURITY.md
├── SUPPORT.md
└── THIRD_PARTY_NOTICES.md
```

See [docs/PROJECT_STRUCTURE.md](docs/PROJECT_STRUCTURE.md) for a directory-by-directory description.

## Configuration

### Spotify

Luma asks you to create a small Spotify developer application and paste its Client ID. This is required because playback authenticates as librespot's shared client ID, whose Web API quota is exhausted across all librespot-based clients; search needs an application you own.

1. Open the in-app Spotify setup.
2. Create a Spotify developer application.
3. Add the redirect URI shown by Luma: `http://127.0.0.1:5588/login`.
4. Paste the Client ID into Luma and authorize the Premium account.

The optional Spotify Web Playback fallback needs a developer application with the **Web Playback SDK** enabled and the same redirect URI. It uses PKCE and stores its tokens separately; no client secret is embedded.

### YouTube Music

Public search and streams work without an account. Sign in with Google to read your library, playlists, uploads, and channel. Luma uses the vendored `innertube` module for signed-in requests and NewPipeExtractor for public extraction.

### Local files

Grant the audio read permission. Luma reads music from Android's MediaStore, so files must be indexed by the system. Downloading is handed to a separate downloader app; Luma reads what appears in the media index.

### Updates

The in-app updater checks this repository's GitHub Releases. It compares versions numerically, downloads the matching APK, and hands the install to Android's installer. Android refuses an update signed with a different key than the installed build.

## Permissions and privacy

Luma requests only the permissions its features need:

- Internet and network state for streaming and metadata.
- Wake lock and foreground service permissions for playback and downloads.
- Notification permission for playback and download notifications.
- Audio read permission for local music.
- Permission to install unknown apps for the self-updater.
- Modify audio settings for the reverb effect.

There is **no analytics, telemetry, crash-reporting service, or advertising SDK**. Credentials are stored on the device in encrypted storage. Spotify, YouTube, and other requests go directly from the phone to the respective services; there is no Luma server. A crash report is written locally and shared only if you choose to send it, after account details are redacted.

See [PRIVACY.md](PRIVACY.md), [docs/PRIVACY.md](docs/PRIVACY.md), and [docs/PERMISSIONS.md](docs/PERMISSIONS.md) for the details.

## Troubleshooting

- **Spotify playback does not start:** confirm Premium, that the Client ID is correct, and that `http://127.0.0.1:5588/login` is registered exactly.
- **YouTube Music returns extraction errors:** YouTube changes its player often. Update Luma to the latest release; if the problem persists, open an issue with the report from **Settings → About → Save a report**.
- **Local music is missing:** grant the audio permission and confirm the files are indexed by the system.
- **A release build fails:** check that platform 37 is installed, JitPack is reachable, the NDK and Rust targets match, and Gradle has enough memory.
- **An update will not install:** the new APK must be signed with the same key as the installed build. Do not mix debug and release builds.
- **A Spotify link does not open in Luma:** Android 12+ requires you to choose the app under **Open by default** for web links; Spotify's `spotify:` links are handled directly.

More in [docs/TROUBLESHOOTING.md](docs/TROUBLESHOOTING.md) and [FAQ.md](FAQ.md).

## Contributing

Issues, discussions, and pull requests are welcome.

- **Bug reports:** use the [issue forms](https://github.com/sabeel-sufiyan/Luma-music/issues/new/choose).
- **Questions and ideas:** use [Discussions](https://github.com/sabeel-sufiyan/Luma-music/discussions).
- **Security issues:** do not open a public issue. See [SECURITY.md](SECURITY.md).
- **Pull requests:** read [CONTRIBUTING.md](CONTRIBUTING.md) and follow the [Code of Conduct](CODE_OF_CONDUCT.md).

Before opening a pull request:

```bash
cd source
./gradlew :app:testDebugUnitTest
```

Keep changes focused, update documentation when behaviour changes, and never commit keystores, tokens, or generated build artifacts.

## Roadmap

Completed and planned work is tracked in [ROADMAP.md](ROADMAP.md). The short version:

- **Completed:** v1.0.0 rebrand, Liquid Glass interface, Spotify/YouTube/local playback, CI and release pipeline; v1.1.0 Theme Studio, background customization and liquid-glass controls.
- **In progress:** repository and documentation modernization.
- **Planned:** real device screenshots, Theme Studio, background customization, accessibility audit, broader device testing, and further localization.

The roadmap is directional, not a promise of dates.

## License and third-party attribution

Luma Music is distributed under the **GNU General Public License, version 3 or later**. The full text is in [LICENSE](LICENSE) and [LICENSES/GPL-3.0-or-later.txt](LICENSES/GPL-3.0-or-later.txt).

Some components carry their own terms, which the project licence does not replace:

- **Spicy Lyrics** — AGPL-3.0
- **Bungee** — MPL-2.0
- **librespot** — MIT
- **NewPipeExtractor** and **MetrolistExtractor** — GPL-3.0
- **AndroidLiquidGlass** — Apache-2.0
- **Phosphor Icons** — MIT
- **Instrument Serif** — OFL-1.1
- **Soloist runtime** — LGPL-2.1-or-later and GPL-3.0 with the GCC Runtime Library Exception

The complete inventory is in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) and [LICENSES/](LICENSES/). The upstream project and the rebrand record are in [docs/UPSTREAM_ATTRIBUTION.md](docs/UPSTREAM_ATTRIBUTION.md); credits are in [AUTHORS.md](AUTHORS.md) and [NOTICE.md](NOTICE.md).

Luma is not affiliated with, endorsed by, or sponsored by Spotify AB, Google LLC, or YouTube. Spotify and YouTube Music are trademarks of their respective owners.

## Developer and support

**Umaiz Sufiyan** — independent student developer.

- GitHub: [@sabeel-sufiyan](https://github.com/sabeel-sufiyan)
- Repository: <https://github.com/sabeel-sufiyan/Luma-music>
- Releases: <https://github.com/sabeel-sufiyan/Luma-music/releases>
- Issues: <https://github.com/sabeel-sufiyan/Luma-music/issues/new/choose>
- Discussions: <https://github.com/sabeel-sufiyan/Luma-music/discussions>

For support options and response expectations, see [SUPPORT.md](SUPPORT.md).
