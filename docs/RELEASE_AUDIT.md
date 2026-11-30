# Release audit — Luma Music v1.1.0

**Release:** [v1.1.0 — Luma Music](https://github.com/sabeel-sufiyan/Luma-music/releases/tag/v1.1.0)
**Workflow run:** [46291455178 — Android Release · Build, sign and publish release](https://github.com/sabeel-sufiyan/Luma-music/actions/runs/46291455178) — **success**
**Published:** 2026-11-29T17:55:23Z (not a draft, not a prerelease)
**Build:** GitHub Actions (`Android Release`), triggered by the `v1.1.0` tag push
**Version:** `versionName 1.1.0`, `versionCode 2`, application ID `com.umaiz.luma`

## What the release build did

The `Android Release` workflow for tag `v1.1.0`:

1. Checked out the source at the tag.
2. Set up JDK 21 + Android toolchain, validated the Gradle wrapper.
3. Resolved the release version from `source/app/build.gradle.kts` and confirmed it
   matched the tag (`v1.1.0`).
4. Confirmed the release signing secrets were configured and decoded the keystore.
5. Ran the unit tests (`:app:testReleaseUnitTest`).
6. Built the release APKs (`:app:assembleRelease -Pluma.allAbis=true`).
7. Verified the APK signatures with `apksigner verify`.
8. Staged `Luma-v1.1.0-arm64.apk`, `Luma-v1.1.0-universal.apk` and `SHA256SUMS.txt`.
9. Published the GitHub release and uploaded the APK artifact.

The first run of this pipeline for `v1.1.0` failed at the unit-test/compile step
(`SettingsScreen.kt` column invocation, unresolved theme title resource,
`ThemeStudio` colour-list type mismatch). Both were fixed and the tag was moved to
the fixing commit and the workflow re-run; the re-run **completed successfully**.

## Release assets and checksums

| Asset | SHA-256 |
| --- | --- |
| `Luma-v1.1.0-arm64.apk` | `4ac19cecc9969dd03fb3b848ada8bac25cf89f75d7d4a2680e3328dcc929c794` |
| `Luma-v1.1.0-universal.apk` | `9f40ea839376269a2fa672bda5200494970d6037013bbe7e65eb93384c350b0c` |

`SHA256SUMS.txt` (published with the release) contains the two hashes above and was
re-verified against freshly downloaded copies of the assets.

## Signing

- The release keystore is not committed; the workflow writes `source/keystore.properties`
  from the `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`
  and `ANDROID_KEY_PASSWORD` repository secrets.
- The keystore was decoded inside the workflow and the release build signed through it.
- `apksigner verify` passed on both `app-arm64-v8a-release.apk` and
  `app-universal-release.apk`, and the publish step ran only after a green
  unit-test + build + verify sequence.
- The local working-copy keystore (`$HOME/luma-signing/luma-release.jks`) could not be
  opened with `keytool` (`UnrecoverableKeyException: … BadPaddingException: Given final
  block not properly padded`; the file content is PKCS12 while the store password/key
  material did not decrypt cleanly). The published artefacts were signed by the
  workflow's own keystore, which verified cleanly; the local keystore was left untouched.

## What shipped in v1.1.0

- Version bump: `versionCode 2`, `versionName "1.1.0"`, app ID `com.umaiz.luma`,
  minSdk 26, targetSdk 35, compileSdk 37.
- Rebrand from Square to Luma Music completed for the user-facing surface and internal
  identifiers (`luma_*` preferences, mix stores, cover keys, web-SDK channels, bridge and
  thread names); upstream attribution retained.
- Theme Studio: 12 built-in presets, 15-control colour editor with hex input, custom
  theme save/rename/duplicate/edit/delete, live preview and apply, persistence, export and
  import hooks, system light/dark and AMOLED support, background and Liquid Glass controls.

## Audit lists

### Changed files (this release line)

- `source/app/build.gradle.kts` — version 2 / 1.1.0, app ID, SDK levels.
- `source/app/src/main/java/com/umaiz/luma/ui/theme/ThemeStudio.kt` — Theme Studio screen,
  presets, colour editor, apply/persist.
- `source/app/src/main/java/com/umaiz/luma/ui/theme/Theme.kt` — `LumaTheme` custom palette.
- `source/app/src/main/java/com/umaiz/luma/ui/settings/SettingsScreen.kt` — Theme page.
- `source/app/src/main/res/values/strings.xml` — theme strings, presets, colour labels.

### Removed branding

- Old creator's personal donation link (`ko-fi.com/lelonio`) and its support tile.
- Remaining old-identity internal identifiers (Square preferences, cover keys, channels).

### New branding

- Luma wordmark (L-U-M-A), Luma theme, Luma package namespace, Luma credentials/prefs,
  Luma web-SDK channels, Luma updater.

### Presets and controls

- 12 built-in presets: Luma Light, Luma Dark, AMOLED Black, Lavender Mist, Ocean Blue,
  Midnight Blue, Forest Green, Sunset, Rose, Graphite, Minimal White, Material Glass.
- 15 colour controls: primary, secondary, accent, background, surface, card, text,
  secondary text, navigation bar, icon, slider, progress, player controls, selected,
  unselected.

### Tests

- `:app:testReleaseUnitTest` ran as part of the release workflow and passed before the
  release build.

### Builds

- Published by GitHub Actions only; no local build was used for the release artefact.

### Release URLs

- Release: https://github.com/sabeel-sufiyan/Luma-music/releases/tag/v1.1.0
- Run: https://github.com/sabeel-sufiyan/Luma-music/actions/runs/46291455178
- Workflow: `.github/workflows/android-release.yml`
- Tag: `v1.1.0`
