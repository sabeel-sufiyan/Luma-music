<p align="center">
  <img src="source/docs/luma.png" width="140" alt="Luma Music">
</p>

# Luma Music

**Music, beautifully fluid.**

Luma Music is a free, open-source Android music client for **Spotify Premium** and **YouTube Music**, built around a Liquid Glass interface. It is a rebranded fork of [Square](https://github.com/Lelonio/Square) by [Lelonio](https://github.com/Lelonio), maintained by **Umaiz Sufiyan**.

The upstream feature set is preserved. The identity, interface and distribution are Luma's own.

## Features

### Interface

- Liquid Glass design: frosted glass layers, real background blur, refraction and shape morphing.
- AMOLED dark surfaces with translucent glass layers.
- Graceful fallback below the shader's supported version.

### Playback

- Spotify Premium playback through a re-implementation of the Spotify protocol, backed by a vendored Rust engine.
- YouTube Music playback, including the Web Playback SDK path for accounts the default player does not serve.
- Local device library playback.
- Background playback, media notifications, Bluetooth and headset controls.
- Queue management, shuffle, repeat, smart shuffle and crossfade.
- Independent speed and pitch control, reverb and effect presets, per-output equalizer, sleep timer.
- Playback history and recap.

### Library and discovery

- Albums, artists, playlists, liked songs, downloads and offline playback.
- New releases from followed artists.
- Search across the supported backends, with history.

### Lyrics

- Synced and unsynced lyrics, karaoke highlighting, translation, pronunciation and credits.

## Screenshots

No screenshots of the running application are included in this repository yet.

When captures are added, they will live in `source/docs/screenshots/`, for example:

```text
source/docs/screenshots/
  01-home.png
  02-library.png
  03-player.png
```

Add captures from a real device or emulator and keep them current; do not add placeholder images.

The application icon is at [`source/docs/luma.png`](source/docs/luma.png).

## Download

Luma distributes itself through its own GitHub Releases. The Play Store is not a distribution channel for it.

- Latest release: <https://github.com/sabeel-sufiyan/Luma-music/releases/latest>
- Releases page: <https://github.com/sabeel-sufiyan/Luma-music/releases>
- Release endpoint used by the in-app updater: <https://api.github.com/repos/sabeel-sufiyan/Luma-music/releases/latest>

Each release carries the APK files and a checksum file:

- `Luma-v<version>-arm64.apk`
- `Luma-v<version>-universal.apk`
- `SHA256SUMS.txt`

## Installation

1. Download the ARM64 APK (or the universal APK) from the latest release.
2. Open the file. Android asks to allow installs from the browser or file manager if that has not been allowed.
3. Confirm the install.

Requirements:

- Android 8.0 (API 26) or newer.
- An ARM64 device for the 64-bit build; the universal APK covers other configurations.
- Spotify Premium for Spotify playback. A free account can sign in, but Spotify does not stream to a client of this kind.

## Automatic updates

Luma ships an update mechanism that checks its own GitHub Releases for a newer version and offers to install it over the current build.

- The update source is exclusively the project's own GitHub repository.
- The installed version is compared against the offered one, numerically, with pre-release ordering.
- Installing an update is handed to Android's own installer and confirmed by the user; Android itself refuses an update signed with a different key than the installed build.

## Building from source

### Requirements

| Requirement | Version |
| --- | --- |
| JDK | 17 or newer (CI uses 21) |
| Gradle | 9.3.0 (via the wrapper) |
| Android Gradle Plugin | 8.13.2 |
| Kotlin | 2.3.21 |
| compileSdk / targetSdk / minSdk | 37 / 35 / 26 |
| NDK | 28.2.13676358 |
| Rust | stable, with `cargo-ndk` and the `aarch64-linux-android` target |
| CMake | 3.22.1 (as shipped with the NDK) |

### Commands

```bash
git clone https://github.com/sabeel-sufiyan/Luma-music.git
cd Luma-music
cd source
./gradlew :app:assembleDebug
```

Release builds need the release keystore; see [source/docs/BUILDING.md](source/docs/BUILDING.md).

```bash
./gradlew :app:assembleRelease -Pluma.allAbis=true
```

## Contributing

Issues and pull requests are welcome at the [repository issue tracker](https://github.com/sabeel-sufiyan/Luma-music/issues/new/choose).

Before opening a pull request, run the unit tests:

```bash
./gradlew :app:testDebugUnitTest
```

See [source/docs/DEVELOPMENT.md](source/docs/DEVELOPMENT.md) for the module layout and the parts of the codebase that are easy to get wrong.

## Licence

Luma Music is distributed under the **GNU General Public License, version 3 or later**, with components under other licences (notably AGPL-3.0, MPL-2.0 and MIT) — see [source/THIRD_PARTY_NOTICES.md](source/THIRD_PARTY_NOTICES.md) and the [source/LICENSES](source/LICENSES/) directory.

## Developer and support

**Umaiz Sufiyan** — [GitHub](https://github.com/sabeel-sufiyan)

- Source: <https://github.com/sabeel-sufiyan/Luma-music>
- Releases: <https://github.com/sabeel-sufiyan/Luma-music/releases>
- Issues: <https://github.com/sabeel-sufiyan/Luma-music/issues/new/choose>
