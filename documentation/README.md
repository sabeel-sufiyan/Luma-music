<p align="center">
  <img src="docs/luma.png" width="120" alt="Luma Music">
</p>

<h1 align="center">Luma Music</h1>

<p align="center"><em>Music, beautifully fluid.</em></p>

<p align="center">
  <a href="https://github.com/sufiyan-sabeel/luma/releases/latest"><img src="https://img.shields.io/github/v/release/sufiyan-sabeel/luma?label=release" alt="Latest release"></a>
  <a href="https://github.com/sufiyan-sabeel/luma/issues"><img src="https://img.shields.io/github/issues/sufiyan-sabeel/luma" alt="Issues"></a>
  <a href="LICENSE"><img src="https://img.shields.io/github/license/sufiyan-sabeel/luma" alt="Licence"></a>
</p>

Luma is a free, open-source Android music client for **Spotify Premium** and **YouTube Music**, built around a Liquid Glass interface: AMOLED dark surfaces, translucent glass layers, real background blur, and album artwork presented as the thing the app is about rather than as a thumbnail.

It is a fork of [Square](https://github.com/Lelonio/Square) by [Lelonio](https://github.com/Lelonio), rebranded and maintained by **Umaiz Sufiyan**. Every feature of the upstream application is preserved; nothing was removed to make the rebranding easier.

---

## Features

**Playback**
- Spotify playback through a re-implementation of Spotify's own protocol, so no Spotify app is required
- YouTube Music playback, including a Web Playback SDK path for accounts the default player refuses
- Local music files from the device library
- Background playback, media notifications, Bluetooth and headset controls
- Queue management, shuffle, repeat, smart shuffle
- Independent speed and pitch controls, a Stretch engine, reverb and effect presets
- Per-output equalizer with its own curve for each audio device
- Sleep timer, playback history, recap statistics

**Library and discovery**
- Albums, artists, playlists, liked songs, downloads and offline playback
- Search across both backends, with search history
- New releases from the artists you follow
- Per-playlist sorting, reorderable queue
- Spotify Connect: Luma appears as a device other clients can transfer to

**Lyrics**
- Synced and unsynced lyrics, karaoke highlighting, translation and pronunciation
- Credits: performers, writers, producers

**Interface**
- AMOLED dark Liquid Glass design: frosted layers, fine borders, refraction, morphing shapes
- Home-screen widgets at several sizes, including a themed monochrome form
- Picture-in-picture mini player
- 13 languages, RTL support, accessibility labelling throughout

## Screenshots

Screenshots of the Luma build are not included in this archive. The images under `docs/screenshots` in the upstream project show the pre-rebrand interface and were removed rather than shipped as Luma's; the store listing carries none either. Captures will be added once a build of this fork has been run on a device — see [BUILD_REPORT.md](BUILD_REPORT.md) for why that has not happened yet.

## Installation

### From a release

1. Download the APK for your device from the [latest release](https://github.com/sufiyan-sabeel/luma/releases/latest).
   - `luma-<version>-arm64-v8a.apk` — every phone made in the last decade.
   - `luma-<version>-armeabi-v7a.apk` — pre-2015 hardware.
   - `luma-<version>-universal.apk` — if you do not know which.
2. Open it. Android will ask you to allow installs from your browser or file manager.
3. Luma updates itself: it re-implements Spotify's protocol, so the Play Store is not a distribution channel for it. The app checks its own releases and asks before installing.

### Requirements

- Android 8.0 (API 26) or newer
- **Spotify Premium** for Spotify playback. A free account can sign in, but Spotify does not stream to a client of this kind.
- A Spotify developer application (free to create) for the Spotify backend. Setup is in-app: Luma walks through creating one and pasting its client ID.

## Building

```bash
git clone https://github.com/sufiyan-sabeel/luma.git
cd luma
./gradlew :app:assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/`. A release build needs a keystore — see [docs/BUILDING.md](docs/BUILDING.md).

The full toolchain, in the versions this project is configured for:

| Requirement | Version |
| --- | --- |
| JDK | 17 or newer |
| Gradle | 9.3.0 (via the wrapper) |
| Android Gradle Plugin | 8.13.2 |
| Kotlin | 2.3.21 |
| compileSdk / targetSdk / minSdk | 37 / 35 / 26 |
| NDK | 28.2.13676358 |
| Rust | stable, with `cargo-ndk` and the `aarch64-linux-android` target |
| CMake | as shipped with the NDK (for Bungee) |

The Rust core and the Bungee audio stretcher are built by Gradle; there is no separate step.

### Supported Android versions and architectures

- **Android 8.0 (API 26)** and newer; targets API 35.
- **ABIs:** `arm64-v8a` by default. `armeabi-v7a` and a universal APK are produced when the build is passed `-Pluma.allAbis=true`, which both GitHub workflows do.

## Dependencies

The short version: Jetpack Compose, Media3, Kotlin coroutines and serialization, OkHttp and Retrofit, Ktor, Coil, NewPipeExtractor (YouTube Music), librespot (Spotify, vendored Rust), Bungee (audio stretching, MPL-2.0), AndroidLiquidGlass (the glass renderer), Phosphor Icons, and Spicy Lyrics (AGPL-3.0). Versions are pinned in [`gradle/libs.versions.toml`](gradle/libs.versions.toml); licences are listed in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) and inside the app under Settings → About → Licences.

## Privacy

- No analytics, no telemetry, no crash reporting service, no advertising SDK.
- Credentials are stored on the device in encrypted storage (`androidx.security`), never in this repository and never on a server of ours: there is no server of ours.
- Spotify and YouTube requests go to Spotify, Google and YouTube directly, from the phone.
- The optional Spotify Web Playback mode loads Spotify's official SDK into a WebView at runtime; it is not bundled in the APK.
- A crash report is written locally and sent only if you tap Send, and it is scrubbed of your account first.

## Licence

Luma is distributed under the **GNU General Public License, version 3 or later** (`GPL-3.0-or-later`), inherited from Square. The full text is in [LICENSE](LICENSE) and [LICENSES/](LICENSES/).

Some components carry their own terms, which are not replaced by the above:

- **Spicy Lyrics** (the lyrics animation) — **AGPL-3.0**
- **Bungee** (time-stretching) — **MPL-2.0**
- **librespot** (vendored) — **MIT**
- The Soloist runtime libraries — **LGPL-2.1-or-later** and **GPL-3.0 with the GCC Runtime Library Exception**

If you distribute a modified Luma, the GPL requires you to make the corresponding source available under the same licence, and to keep the upstream copyright notices. Removing the attribution to Lelonio or to any third-party author is not permitted by the licence this project is distributed under.

## Third-party acknowledgements

- **[Lelonio](https://github.com/Lelonio)** — author of Square, the project Luma is forked from. The overwhelming majority of this codebase is theirs.
- **[librespot](https://github.com/librespot-org/librespot)** — the Spotify protocol implementation, vendored under `native/vendor`.
- **[NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor)** — YouTube extraction.
- **[Bungee](https://github.com/DistoStitch/Bungee)** — time-stretching and pitch-shifting.
- **[AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass)** — the glass rendering layer.
- **[Phosphor Icons](https://phosphoricons.com)** — iconography.
- **[Spicy Lyrics](https://github.com/Spikerko/spicy-lyrics)** — the lyrics animation, ported to Compose by [@donutnotnut](https://github.com/donutnotnut).

The complete list, with licences and the files that carry them, is in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

## Developer

**Umaiz Sufiyan** — independent student developer building open-source software.

- GitHub: [@sufiyan-sabeel](https://github.com/sufiyan-sabeel)
- Project: [sufiyan-sabeel/luma](https://github.com/sufiyan-sabeel/luma)

## Contributing

- **Something broken:** [open an issue](https://github.com/sufiyan-sabeel/luma/issues). If the app closed or froze, attach a report from Settings → About → Save a report.
- **A question:** [Discussions](https://github.com/sufiyan-sabeel/luma/discussions/categories/q-a).
- **An idea:** [Discussions, Ideas](https://github.com/sufiyan-sabeel/luma/discussions/categories/ideas).
- **Code:** fork, branch, and open a pull request. [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md) describes the module layout and the parts of the codebase that are easy to get wrong.

Luma is not affiliated with, endorsed by, or sponsored by Spotify AB, Google LLC or YouTube. Spotify and YouTube Music are trademarks of their respective owners. Respect their terms of service: nothing here is intended to bypass a subscription or to grant access you have not paid for.
