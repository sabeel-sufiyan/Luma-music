# Upstream attribution and rebranding record

Square (upstream) → Luma Music. What the old identity was, where it lived, what was changed, what was deliberately kept, and why.

- Upstream: https://github.com/Lelonio/Square (commit cloned: `HEAD` of the default branch, 2026-11-29)
- Repository: https://github.com/sabeel-sufiyan/Luma-music
- New identity: **Luma Music**, tagline *Music, beautifully fluid.*, developer **Umaiz Sufiyan**, application ID **com.umaiz.luma**, version **1.1.0**, licence **GPL-3.0-or-later**

## 1. What the old identity was

| Surface | Old value |
| --- | --- |
| Application label | `Square` |
| Application ID | `dev.lelonio.square` |
| Kotlin namespace | `dev.lelonio.square` |
| Root Gradle project | `Spot` |
| Theme | `Theme.Square` |
| App classes | `SquareApplication`, `SquareApp`, `SquareTheme`, `SquarePlayer`, `SquareWidget`, `SquareWordmark`, `SquareBottomBar`, `SquareTitle`, … |
| Native library | `libsquarecore.so` (Rust crate `squarecore`) |
| JNI symbols | `Java_dev_lelonio_square_nativecore_NativeBridge_*` (84 functions) |
| Web Playback bridge | JavaScript interface `SquareSdk` |
| Widget resources | `widget_square*.xml`, `square_widget_info.xml`, `square_widget_tile_info.xml` |
| Gradle property | `-Psquare.allAbis` |
| Notification channel | `square_login` |
| Stored credentials | files `square_tokens`, `square_youtube_account`; prefs `square_keys` |
| Version | `versionCode 75`, `versionName 2.11.3` |
| Developer | Lelonio (https://github.com/Lelonio), Ko-fi `ko-fi.com/lelonio` |
| Community | Telegram group, GitHub Discussions under `Lelonio/Square` |
| Icon | wave over a round plate, drawn from `app/icon-src/icona.png` / `wave-square.svg` |
| Updater | GitHub releases of `Lelonio/Square` |

## 2. Files changed

Counted with `git status` against the upstream commit:

| Category | Count |
| --- | --- |
| Kotlin files moved to the new package | 338 |
| Other files modified (build, manifest, resources, Rust, CI, docs) | 74 |
| Files and directories renamed | 18 |
| Files added | 11 |
| Files removed | 7 |
| **Total paths touched** | **486** |

The 443 Kotlin files in the repository are all still present: 338 moved to `com/umaiz/luma`, the other 105 (in `innertube/`, `soloist/` and elsewhere) keep their own packages and were untouched.

### Renamed

Directories:

- `app/src/main/java/dev/lelonio/square` → `app/src/main/java/com/umaiz/luma`
- `app/src/dev/java/dev/lelonio/square` → `app/src/dev/java/com/umaiz/luma`
- `app/src/test/java/dev/lelonio/square` → `app/src/test/java/com/umaiz/luma`

Kotlin files (5):

- `SquareApplication.kt` → `LumaApplication.kt`
- `ui/SquareApp.kt` → `ui/LumaApp.kt`
- `ui/components/SquareTitle.kt` → `ui/components/LumaTitle.kt`
- `ui/glass/SquareBottomBar.kt` → `ui/glass/LumaBottomBar.kt`
- `widget/SquareWidget.kt` → `widget/LumaWidget.kt`

Resources (8):

- `layout/widget_square{,_column,_column_tight,_compact,_small,_tile}.xml` → `layout/widget_luma*.xml`
- `xml/square_widget_info.xml` → `xml/luma_widget_info.xml`
- `xml/square_widget_tile_info.xml` → `xml/luma_widget_tile_info.xml`

Artwork (2):

- `app/icon-src/wave-square.svg` → `app/icon-src/luma-wave.svg` (replaced with new artwork)
- `docs/square.png` → `docs/luma.png` (replaced with new artwork)

### Added

- Root `README.md`, `CHANGELOG.md`, `THIRD_PARTY_NOTICES.md`, this attribution record, `LICENSES/` (9 licence texts), `docs/BUILDING.md`, `docs/RELEASE_PROCESS.md`, `fastlane/.../changelogs/1.txt`

### Removed

| Removed | Why |
| --- | --- |
| `.github/FUNDING.yml` | pointed at the upstream author's Ko-fi; a donation made "for Luma" would have gone elsewhere |
| `docs/TELEGRAM.md`, `scripts/telegram-release.py`, `scripts/tests/test_telegram_release.py`, `.github/workflows/telegram-release.yml` | the Telegram community and release announcer belong to upstream |
| `docs/FDROID-RFP.md`, `docs/FDROID.md` | upstream's F-Droid packaging request and listing status; neither describes this fork |
| `docs/screenshots/` (15 images), `fastlane/.../images/phoneScreenshots/` (5 images) | they show the pre-rebrand interface |
| `fastlane/.../changelogs/46.txt … 62.txt` (17 files) | release notes for upstream versions under a versionCode this fork does not use |

## 3. Branding removed from the user-facing surface

- **Launcher:** label `Luma`, new adaptive icon, round icon, themed monochrome icon, new notification small icon, new in-app wordmark path.
- **Window theme:** `Theme.Square` → `Theme.Luma`.
- **Strings:** every occurrence of "Square" as the app's name replaced with "Luma" in all 13 locales (`values`, `de`, `es`, `fr`, `hi`, `it`, `ja`, `ko`, `pt`, `ru`, `tr`, `vi`, `b+zh+CN`) — 25 strings in the English base file alone, including `app_name`, onboarding copy, error messages, recap statistics and widget labels.
- **About page:** developer card now reads *Umaiz Sufiyan · Independent Student Developer · Music, beautifully fluid.* with the GitHub avatar from `github.com/sabeel-sufiyan.png`; version line reads `Luma <version>`; two buttons — **Luma on GitHub** → `https://github.com/sabeel-sufiyan/Luma-music` and **Report an issue** → `https://github.com/sabeel-sufiyan/Luma-music/issues`; an **Original project (Square by Lelonio)** row → `https://github.com/Lelonio/Square`.
- **Help section:** upstream's Telegram link removed; repository, Discussions and issue links point at the fork.
- **Index screen support tile:** relabelled "Support the original developer", pointing at the upstream tip jar (Luma has none).
- **Web Playback:** the JavaScript bridge `SquareSdk` → `LumaSdk` in `WebSdkEngine.kt`, `assets/websdk/player.html` and `scripts/check-web-playback-sdk.mjs`; the player page title and the Spotify Connect device name read "Luma".
- **Self-updater:** `Updater.REPO` → `sabeel-sufiyan/Luma-music`.
- **Store metadata:** title `Luma`, short and full description rebranded, upstream Telegram link replaced with the issue tracker.
- **CI:** artefact names `luma-dev-<sha>`, `luma-<version>-<abi>.apk`, keystore `luma-release.jks`, property `-Pluma.allAbis`.
- **Internal identifiers:** notification channel `luma_login`, credential files `luma_tokens` / `luma_youtube_account`, prefs `luma_keys`. Safe because the package is new: there is no prior install to migrate.

## 4. Legally retained attribution

These are deliberate and must not be removed:

| Retained | Where | Why |
| --- | --- | --- |
| `LICENSE` (GPL-3.0 text) | repository root and `source/LICENSE` | the project's own licence, inherited |
| Upstream copyright notices | throughout the source, `README.md`, `THIRD_PARTY_NOTICES.md` | GPL-3.0 §5 requires them to be kept |
| "a fork of Square by Lelonio" | `README.md`, `THIRD_PARTY_NOTICES.md`, `CHANGELOG.md`, About page, store changelog | GPL-3.0 §5(a): modified versions must carry prominent notices of modification, and the origin must be identifiable |
| `https://github.com/Lelonio/Square` | `SettingsScreen.kt` (`UPSTREAM_URL`), About page | source availability for the upstream project |
| `upstream_project` string | `values/strings.xml` | the About row label |
| Third-party notices: librespot (MIT), Bungee (MPL-2.0), NewPipeExtractor (GPL-3.0), Spicy Lyrics (**AGPL-3.0**), AndroidLiquidGlass, Phosphor, Instrument Serif (OFL-1.1), yt-dlp ejs (Unlicense), meriyah (ISC), astring (MIT), Soloist runtime (LGPL-2.1-or-later / GPL-3.0+GCC RLE) | `THIRD_PARTY_NOTICES.md`, `LICENSES/`, in-app licence list | each carries its own terms, which the fork's licence does not replace |
| `ko-fi.com/lelonio` | `SettingsScreen.kt` (`KOFI_URL`) | the funding link belongs to the upstream author and is labelled as such; inventing a Luma funding address would have been worse |
| `https://lelonio.github.io` | `backend/lyrics/SpicyLyrics.kt` (`ORIGIN`) | a live endpoint owned by upstream that the lyrics feature calls. Changing it to a domain this fork does not control would break the feature |
| `native/vendor/librespot-*` | vendored Rust sources | third-party code, left byte-for-byte as vendored |

## 5. Remaining occurrences and their reasons

Verified with `grep -rI -P "\bSquare(?![a-z])"` and `grep -rI "Lelonio"` over the tree, excluding `.git` and `native/vendor`.

| File | Occurrence | Reason it stays |
| --- | --- | --- |
| `source/app/src/main/java/com/umaiz/luma/ui/settings/SettingsScreen.kt` | `https://github.com/Lelonio/Square` | upstream link on the About page (attribution) |
| `source/app/src/main/res/values/strings.xml` | `Original project (Square by Lelonio)` | attribution label |
| `README.md`, `THIRD_PARTY_NOTICES.md`, `CHANGELOG.md`, `docs/DEVELOPMENT.md`, `source/fastlane/.../changelogs/1.txt` | "fork of Square by Lelonio" | attribution and modification notice |
| `source/app/src/main/assets/ejs/yt.solver.core.min.js`, `yt.solver.lib.min.js` | the token "Square" inside minified third-party solver bundles | vendored third-party code, not branding; edited by nothing |
| `LICENSE`, `LICENSES/*` | copyright and licence texts | must remain verbatim |

Remaining lowercase "square" outside assets: geometry in comments ("the square sleeve", "the two-by-two square"), the widget's own description, and the Maven group `com.squareup.*` (OkHttp, Retrofit — a company name, not this app's branding).

`Spot` as a bare word: none left. `rootProject.name` is now `Luma`.

## 6. How this was verified

The initial rebrand was checked structurally before a compiler was available. The v1.0.0 release workflow has since built, signed, verified and published the APKs through GitHub Actions.

| Check | Result |
| --- | --- |
| `grep` for `dev.lelonio` / `lelonio/square` across the tree | no matches outside the retained attribution listed above |
| `grep` for the token `Square` | only the retained attribution and vendored bundles listed above |
| JNI symbols in `source/native/src/ffi.rs` | 84 of 84 now `Java_com_umaiz_luma_*`, 0 remaining `Java_dev_lelonio_*` |
| Native library name | `lumacore` consistent across `source/native/Cargo.toml` (2), `System.loadLibrary`, `keepDebugSymbols` |
| Package declarations vs. directory layout | `source/app/src/{main,dev,test}/java/com/umaiz/luma/**` match their `package` lines |
| Kotlin brace/paren balance of the hand-edited `SettingsScreen.kt` | balanced, identical to the upstream file's balance |
| XML well-formedness of new/edited drawables | parses (`ElementTree`) |
| Resource references | every renamed widget layout/XML is referenced by its new name in the manifest |
| Android resource ID validity | renamed files keep valid `[a-z0-9_]` names |
| Manifest | `.LumaApplication`, `.ui.MainActivity`, `.widget.LumaWidget`, `@style/Theme.Luma`, `@string/app_name` all resolve to existing symbols |
| Release build | `Android Release` workflow built and signed the v1.0.0 APKs; publication failed at `:app:packageRelease` with `UnrecoverableKeyException: Given final block not properly padded` — the signing failure investigated for v1.1.0 is tracked in [docs/RELEASE.md](RELEASE.md) |

Not proven by CI: behaviour on every device, OEM power policy, or every account/provider combination. Runtime reports belong in the issue tracker, with a report from **Settings → About → Save a report** when possible.
