# Delivery — Luma Music v1.0.0

A rebranded, complete, rebuildable Android music client. Read this first: it says what is here, what is not, and why.

## What is in this archive

```
Luma-Music-v1.0.0/
├── source/            the complete project, ready to build
├── apk/               README.txt explaining why it is empty
├── documentation/
│   ├── README.md              project introduction and build instructions
│   ├── CHANGELOG.md           what changed in this release
│   ├── REBRANDING_AUDIT.md    every branding change, retained attribution, remaining occurrences
│   ├── BUILD_REPORT.md        the build attempt, with the exact errors
│   ├── THIRD_PARTY_NOTICES.md licence inventory
│   └── LICENSES/              9 licence texts (GPL-3.0, AGPL-3.0, LGPL-2.1, MPL-2.0, Apache-2.0, MIT, ISC, OFL-1.1, Unlicense)
├── checksums/SHA256SUMS.txt   SHA-256 of every file above
└── DELIVERY.md                this file
```

`source/` is the same project as `documentation/` describes; the documentation is duplicated at the archive root because a reader should not have to open the tree to find out what they have.

## The application

| | |
| --- | --- |
| Name | **Luma Music** (`Luma` as the launcher label) |
| Tagline | Music, beautifully fluid. |
| Application ID | **`com.umaiz.luma`** |
| Kotlin namespace | `com.umaiz.luma` |
| Version | **1.0.0** (`versionCode` 1) |
| Developer | **Umaiz Sufiyan** — https://github.com/sufiyan-sabeel |
| Repository | https://github.com/sufiyan-sabeel/luma |
| Issues | https://github.com/sufiyan-sabeel/luma/issues |
| Licence | **GPL-3.0-or-later**, with AGPL-3.0 / MPL-2.0 / MIT / Apache-2.0 / LGPL-2.1 / OFL-1.1 components |
| minSdk / targetSdk / compileSdk | 26 / 35 / 37 |
| Architectures | `arm64-v8a` by default; `armeabi-v7a` and universal with `-Pluma.allAbis=true` |
| Upstream | https://github.com/Lelonio/Square — a fork, not a rewrite |

## APKs

**None.** No APK is in this archive and none was fabricated.

| Required output | Status |
| --- | --- |
| `Luma-debug.apk` | **not produced** |
| `Luma-release-unsigned.apk` | **not produced** |
| `Luma-release.apk` (signed) | **not produced** — no keystore exists, and none is included |

Why, in one line: the preparation environment has no Android SDK platform 37, cannot reach `jitpack.io` (where NewPipeExtractor and MetrolistExtractor are published), has 2 GB of RAM against a build configured for 6 GB, and has no Rust toolchain for the playback core. Each is independently fatal; `BUILD_REPORT.md` quotes the actual error for each.

**Build results:** not run to completion. JDK 17, Gradle 9.3.0, Android command-line tools, platform-36 and build-tools 37.0.0 were installed and verified working; Gradle started, then stalled at configuration within the 300-second per-command limit of the environment, with no dependency downloaded.

**Test results:** no tests were run, because no build was produced. What was verified instead, without a compiler:

- all 706 `R.string.*` references resolve to defined strings
- all resource XML files parse
- every `@layout` / `@drawable` / `@mipmap` / `@xml` reference resolves to a file (the only apparent misses are Android framework resources)
- no locale defines a key absent from the base locale
- 84 of 84 JNI symbols renamed, none left on the old package
- native library name consistent in Cargo, `loadLibrary` and Gradle
- package declarations match the new directory layout in all three source sets
- the hand-edited Kotlin file is brace- and paren-balanced

What this does not prove: that the project compiles. Treat the first real build as the test.

## Licence compliance

- **GPL-3.0-or-later preserved.** `LICENSE` untouched; the fork is distributed under the same licence, not a proprietary one.
- **AGPL-3.0 preserved** for Spicy Lyrics, whose terms survive the rebrand.
- **Upstream copyright notices preserved.** Lelonio is credited in `README.md`, `THIRD_PARTY_NOTICES.md`, `CHANGELOG.md`, the About page (an "Original project (Square by Lelonio)" row that links to the upstream repository) and the store changelog.
- **Third-party notices preserved** and inventoried in `THIRD_PARTY_NOTICES.md`; nine licence texts ship in `LICENSES/`.
- **Source availability** is satisfied by shipping the full source and pointing the About page at both repositories.
- **Luma's own contributions** (new icon artwork, About page, package identity, documentation) are © 2026 Umaiz Sufiyan under the same GPL-3.0-or-later.
- **Not claimed:** any ownership of upstream work, any contributor who was not already credited, or any right to the Spotify or YouTube trademarks.

## Rebranding summary

486 paths touched. Old identity (`Square`, `dev.lelonio.square`, `libsquarecore.so`, `Theme.Square`, `Spot`) removed from the interface, the manifest, the resources, the Rust bridge, the CI and the store metadata; new identity applied throughout, including the 84 JNI symbols and the JavaScript bridge name. Upstream attribution retained deliberately in six places, each listed with its reason in `REBRANDING_AUDIT.md` §5.

## Unresolved limitations

1. **No APK, no device test.** See above.
2. **Screenshots are absent.** The upstream images showed the pre-rebrand interface and were removed rather than shipped as Luma's. None were captured, because no build was run.
3. **`compileSdk = 37`** could not be satisfied here (the reachable SDK index stops at 36). The value is upstream's and was left alone: lowering it is a functional change, not a rebranding one, and it should be done deliberately, with a build to prove it.
4. **Localised strings.** The rebrand changed the app's *name* in all 13 locales, but the new About-page strings (`developer_name`, `developer_role`, `tagline`, `luma_on_github`, `report_an_issue`, `upstream_project`, `support_upstream`) exist only in English. Android falls back to English for the rest; translating them is a follow-up.
5. **Funding link.** The support tile points at the upstream author's tip jar, labelled "Support the original developer". Luma has no funding page of its own, and inventing one would have been worse than being explicit.
6. **The self-updater** points at `sufiyan-sabeel/luma` releases. Until a release with an APK asset exists there, the update check will find nothing — correct behaviour, not a bug.
