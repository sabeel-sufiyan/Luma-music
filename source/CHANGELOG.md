# Changelog

All notable changes to Luma Music are recorded here. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project uses [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

Luma is a fork of [Square](https://github.com/Lelonio/Square). Upstream's own history is in that repository; this file starts at the fork.

## [1.0.0] — 2026-11-29

First release of Luma Music. Version numbering restarts at 1.0.0 because the application identity, the package and the distribution channel are new; the functionality underneath is the upstream 2.11.x codebase.

### Added

- **New identity.** App name "Luma Music", tagline "Music, beautifully fluid.", developer Umaiz Sufiyan, and a reworked About page carrying the developer card, the version and build type, the licence list, a working **Luma on GitHub** button and a working **Report an issue** button.
- **Original icon set.** A new mark — a tapered sound wave in silver-to-cyan glass on graphite — drawn at every density, plus adaptive icon, themed monochrome form, notification icon, in-app wordmark, social preview and store icon. Source artwork in `app/icon-src/luma-wave.svg`.
- **Upstream attribution row** on the About page and in the in-app licence screen: the GPL asks a fork to point back at what it came from.
- `README.md`, `CHANGELOG.md`, `THIRD_PARTY_NOTICES.md`, `REBRANDING_AUDIT.md`, `BUILD_REPORT.md`, `LICENSES/`, `docs/BUILDING.md`, `docs/RELEASE.md`.

### Changed

- **Application ID and Kotlin namespace:** `dev.lelonio.square` → `com.umaiz.luma`, across all source sets, the manifest, ProGuard rules, deep links and the dev source set.
- **Native bridge:** the Rust layer's 84 JNI symbols renamed to match the new package (`Java_com_umaiz_luma_*`), and the Rust cdylib renamed `squarecore` → `lumacore` (Cargo, `System.loadLibrary`, `keepDebugSymbols`).
- **Resources:** widget layouts and info XML renamed `widget_square*` → `widget_luma*` / `square_widget*` → `luma_widget*`; theme `Theme.Square` → `Theme.Luma`; `SquareApplication`, `SquareApp`, `SquareTheme`, `SquareWidget` and friends renamed to `Luma*`.
- **Web SDK bridge:** the JavaScript interface `SquareSdk` → `LumaSdk`, including the player page it talks to, so Spotify Connect shows the device as "Luma Web Player".
- **Version:** `versionCode` 75 → 1, `versionName` 2.11.3 → 1.0.0.
- **Gradle property:** `-Psquare.allAbis` → `-Pluma.allAbis`; CI artefact and keystore names `square-*` → `luma-*`.
- **Root project name:** `Spot` → `Luma`.
- **Update channel:** the self-updater now checks `sufiyan-sabeel/luma` releases.
- **Support tile:** relabelled "Support the original developer" and left pointing at the upstream author's tip jar, since Luma has no funding page of its own.
- **Store metadata:** new English title, short and full description; changelogs restarted at version 1.

### Removed

- Upstream's Telegram community links (the app's Help section, the README, the store description, `docs/TELEGRAM.md`, `scripts/telegram-release.py`, the Telegram release workflow). A fork with no community of its own should not advertise someone else's as its own.
- `.github/FUNDING.yml` — it pointed at the upstream author's account, which would misdirect a donation made in Luma's name.
- Upstream's screenshots (in `docs/screenshots` and in the store listing), which showed the pre-rebrand interface.
- Upstream's F-Droid packaging request document (`docs/FDROID-RFP.md`), which describes an application that no longer exists under this identity.

### Not changed, deliberately

- Every playback, library, lyrics, effects, download and integration feature of upstream 2.11.3. No feature was removed to make the rebranding easier.
- Upstream copyright notices, the `LICENSE` file, and every third-party licence notice.

### Known limitations

- **No APK is attached to this release.** The environment this release was prepared in has no Android SDK, NDK or Rust toolchain, cannot reach `jitpack.io` (which two required dependencies come from), and has 2 GB of RAM against a project that asks Gradle for 6 GB. See [BUILD_REPORT.md](BUILD_REPORT.md) for the exact findings. The source is complete and rebuildable; the binary must be built on a normal workstation or by the GitHub workflow.
- Nothing in the rebrand has been verified on a running device, because nothing was built. Files were checked structurally (XML parses, Kotlin brace/paren balance, no stale identifiers) but not compiled.
