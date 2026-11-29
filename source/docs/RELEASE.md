# Releasing Luma

How a version of Luma gets from a commit to something people install.

## Version numbers

Two values in `app/build.gradle.kts`:

```kotlin
versionCode = 1        // integer, must increase with every published build
versionName = "1.0.0"  // what people read
```

`versionCode` is what Android and the self-updater compare. It must go up for
every release, including a rebuild of the same `versionName`; Android refuses an
APK whose code is not higher than the installed one.

Luma's self-updater reads releases from `https://github.com/sufiyan-sabeel/luma`
(`Updater.REPO`). It compares `versionName` numerically and offers the APK asset
of the release it finds, so a release must carry an APK asset whose name matches
what the workflow uploads.

## The workflow

`.github/workflows/release.yml` builds and publishes on a tag. It expects four
repository secrets:

| Secret | What it holds |
| --- | --- |
| `KEYSTORE_BASE64` | the release keystore, base64-encoded (`base64 -w0 luma-release.jks`) |
| `KEYSTORE_PASSWORD` | the store password |
| `KEY_ALIAS` | the key alias, `luma` if you followed `docs/BUILDING.md` |
| `KEY_PASSWORD` | the key password |

The workflow decodes the keystore to `$RUNNER_TEMP/luma-release.jks`, writes a
`keystore.properties` for the build, assembles with `-Pluma.allAbis=true`, and
uploads `luma-<version>-<abi>.apk` and the universal APK to the release.

Signing credentials never enter the repository, the APK contents, or the build
log. The release keystore must never be committed: anyone holding it can sign an
update that your users' phones will accept.

## Checklist

1. Update `versionCode` and `versionName`.
2. Add the release's section to `CHANGELOG.md`.
3. Add `fastlane/metadata/android/en-US/changelogs/<versionCode>.txt` — one
   paragraph, it is what the store listing shows.
4. Commit, tag `v<versionName>`, push the tag.
5. Watch the workflow; it attaches the APKs to the release it creates.
6. Verify the published artefacts, not the build log:
   ```bash
   sha256sum luma-<version>-arm64-v8a.apk
   apksigner verify --print-certs luma-<version>-arm64-v8a.apk
   aapt2 dump badging luma-<version>-arm64-v8a.apk | head -3   # package name, version, label
   ```
   The package must read `com.umaiz.luma`, the label `Luma`, and the certificate
   must be the release key — not the debug key, which is what an unconfigured
   build silently falls back to.
7. Install it over the previous version on a real device and open Settings →
   About: the version, the developer card and both buttons should be right.

## What not to do

- Do not publish an APK built with the debug key. Every machine's debug key is
  the same public key; anyone could sign a "Luma update" with it.
- Do not reuse the upstream project's signing key, or any key you did not create
  for this fork.
- Do not rename the application ID after the first release. Android treats a new
  ID as a different app: existing installs do not update, they sit beside it.
- Do not publish a build you have not installed and opened at least once.
