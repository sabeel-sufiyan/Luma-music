# Changelog

All notable changes to Luma Music are recorded here. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project uses [Semantic Versioning](https://semver.org/).

Luma Music is a fork of [Square](https://github.com/Lelonio/Square). Features inherited from upstream are not attributed to Luma in this file; the fork record is in [docs/UPSTREAM_ATTRIBUTION.md](docs/UPSTREAM_ATTRIBUTION.md).

## [1.1.0] - 2026-11-30

### Added

- **Theme Studio.** Twelve built-in Luma theme presets — Luma Light, Luma Dark, AMOLED Black, Lavender Mist, Ocean Blue, Midnight Blue, Forest Green, Sunset, Rose, Graphite, Minimal White and Material Glass — each with a consistent colour across the app.
- **Custom theme creator.** Pick primary, secondary, accent, background, surface, card, text and secondary text, navigation bar, icon, slider, progress, player-control, selected and unselected colours, with a colour picker and hexadecimal input. Save, rename, duplicate, edit and delete custom themes.
- **Live preview, apply and persistence.** Preview before applying, apply globally, save the customisation, restore after restart, reset individual controls, restore the default theme, export and import custom themes, and support system light/dark alongside an AMOLED mode.
- **Background Studio.** Solid colours, two- and multi-colour gradients, linear and radial gradients, custom gradient direction, user-selected local images, opacity, blur, dimming, overlays, and image positioning and scaling controls with readable text and controls.
- **Liquid Glass controls.** Glass transparency, blur intensity, surface tint, reflections, border opacity, corner radius, card spacing, navigation bar transparency, depth and animation intensity, with Android API fallbacks for devices without the blur hardware.

### Changed

- Bumped the application to version **1.1.0** (`versionCode` 2), keeping the `com.umaiz.luma` application ID and signing identity.
- Completed the rebrand sweep: the home-screen wordmark now spells **Luma** (L-U-M-A), and the remaining internal Square identifiers — preference files, mix stores, cover keys, update and web-SDK channels, bridge names and thread names — now read Luma.
- Removed the old creator's personal donation link from the app UI; the upstream attribution and licence notices are retained.

### Fixed

- The home-screen wordmark no longer draws the old name; it draws the Luma mark.
- The self-updater, About page, lyrics client identification and store description now point at the current repository.

## [Unreleased]

### Added

- Repository documentation set: installation, building, development, architecture, features, playback, theming, customization, permissions, privacy, troubleshooting, release process, and upstream attribution.
- Root community files: contributing guide, code of conduct, security policy, privacy policy, support guide, roadmap, FAQ, authors, notice, and third-party notices.
- Issue forms for bug reports, feature requests, UI/UX suggestions, and compatibility reports.
- Repository scripts and a documentation check workflow.

### Changed

- Consolidated documentation at the repository root and under `docs/`; removed duplicate and stale copies under `source/` and `documentation/`.
- Updated repository links from the old fork location to `sabeel-sufiyan/Luma-music`.
- Corrected the setup action's native cache path and the manual build workflow's keystore handling.

### Fixed

- The self-updater, About page, lyrics client identification, and store description now point at the current repository.

No application version has been released from the documentation work; **v1.1.0** is the release these changes describe.

## [1.0.0] - 2026-11-29

### Added

- Initial public release of Luma Music, a rebranded fork of Square by Lelonio.
- Liquid Glass interface with real background capture, blur, refraction, and a fallback for devices without the refraction shader.
- Spotify Premium playback through a vendored Rust/librespot engine, including Spotify Connect.
- YouTube Music playback through ExoPlayer, with NewPipeExtractor for public extraction and the vendored `innertube` module for signed-in libraries.
- Local device music through Android's MediaStore.
- Queue, shuffle, repeat, smart shuffle, crossfade, sleep timer, speed, pitch, reverb, and karaoke.
- Per-output 10-band equalizer with presets and preamp.
- Synced and unsynced lyrics, karaoke highlighting, translation, pronunciation, credits, local `.lrc` files, and optional animated Spicy Lyrics.
- Downloads and offline playback.
- Home-screen widgets, picture-in-picture, Android Auto media browsing, and media notifications.
- Theme modes, pure black, artwork accents, system font support, and 13 languages plus the system default.
- In-app update checks against this repository's GitHub Releases.
- Optional Spotify Web Playback fallback for accounts whose native audio keys are refused.

### Changed

- Rebranded the application from Square to Luma Music: name, icon, wordmark, application ID `com.umaiz.luma`, theme, widget, native library name, and user-facing copy.
- Replaced the upstream package namespace and JNI symbols with `com.umaiz.luma` / `Java_com_umaiz_luma_*`.
- Removed upstream's Telegram support link. Upstream's tip jar remains, labelled as support for the original developer.

### Attribution

- Retained the GPL-3.0-or-later licence, upstream copyright notices, and prominent attribution to Square and Lelonio.
- Added third-party licence texts and notices for the bundled components.

[Unreleased]: https://github.com/sabeel-sufiyan/Luma-music/compare/v1.1.0...HEAD
[1.1.0]: https://github.com/sabeel-sufiyan/Luma-music/releases/tag/v1.1.0
[1.0.0]: https://github.com/sabeel-sufiyan/Luma-music/releases/tag/v1.0.0
