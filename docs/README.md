# Luma Music documentation

This directory holds the user and developer documentation for Luma Music. The root of the repository has the landing page, community files, and legal notices.

## Start here

| If you want to… | Read |
| --- | --- |
| Install the app and play something | [GETTING_STARTED.md](GETTING_STARTED.md), [INSTALLATION.md](INSTALLATION.md) |
| Understand what the app can do | [FEATURES.md](FEATURES.md), [PLAYBACK.md](PLAYBACK.md) |
| Change how it looks and sounds | [THEMING.md](THEMING.md), [CUSTOMIZATION.md](CUSTOMIZATION.md) |
| Build it yourself | [BUILDING.md](BUILDING.md) |
| Work on the code | [DEVELOPMENT.md](DEVELOPMENT.md), [ARCHITECTURE.md](ARCHITECTURE.md), [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) |
| Fix a problem | [TROUBLESHOOTING.md](TROUBLESHOOTING.md), [FAQ.md](../FAQ.md) |
| Know what data leaves the phone | [PRIVACY.md](PRIVACY.md), [PERMISSIONS.md](PERMISSIONS.md) |
| Publish a release | [RELEASE_PROCESS.md](RELEASE_PROCESS.md) |
| Understand the Spotify Web Playback fallback | [WEB_PLAYBACK_SDK.md](WEB_PLAYBACK_SDK.md) |
| Know what came from upstream | [UPSTREAM_ATTRIBUTION.md](UPSTREAM_ATTRIBUTION.md) |

## All pages

### Using Luma

- [GETTING_STARTED.md](GETTING_STARTED.md) — first launch, provider setup, and the main screens.
- [INSTALLATION.md](INSTALLATION.md) — APK choice, verification, installation, and updates.
- [FEATURES.md](FEATURES.md) — the feature set, grouped by area.
- [PLAYBACK.md](PLAYBACK.md) — the three playback engines, queue, effects, and limitations.
- [THEMING.md](THEMING.md) — theme modes, glass profiles, colours, and typography.
- [CUSTOMIZATION.md](CUSTOMIZATION.md) — settings map for playback, library, downloads, lyrics, and navigation.
- [PERMISSIONS.md](PERMISSIONS.md) — every permission the app requests and why.
- [PRIVACY.md](PRIVACY.md) — technical privacy notes and the network endpoints used.
- [TROUBLESHOOTING.md](TROUBLESHOOTING.md) — common failures and how to narrow them down.

### Building and contributing

- [BUILDING.md](BUILDING.md) — toolchain, commands, signing, ABIs, and CI.
- [DEVELOPMENT.md](DEVELOPMENT.md) — module layout, conventions, and the couplings that break easily.
- [ARCHITECTURE.md](ARCHITECTURE.md) — how the UI, service, backends, and native core fit together.
- [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) — directory-by-directory map.
- [RELEASE_PROCESS.md](RELEASE_PROCESS.md) — versioning, signing secrets, and the release workflow.

### Reference

- [WEB_PLAYBACK_SDK.md](WEB_PLAYBACK_SDK.md) — the optional Spotify Web Playback recovery path.
- [UPSTREAM_ATTRIBUTION.md](UPSTREAM_ATTRIBUTION.md) — the Square fork, the rebrand, and retained attribution.

## Documentation rules

- Commands are written for a POSIX shell and assume the repository root unless a `cd` is shown.
- Version numbers are the versions verified when the page was written. The authoritative values are in `source/app/build.gradle.kts` and `source/gradle/libs.versions.toml`.
- Links are relative and must resolve from the file that contains them.
- No page claims a feature, screenshot, release, or URL that does not exist in the repository.
- When behaviour changes, update the page and [CHANGELOG.md](../CHANGELOG.md) together.

## Repository checks

The documentation check validates relative links and the issue-form YAML:

```bash
python3 scripts/check_docs.py
```

The same check runs in the `Documentation` workflow. See [CONTRIBUTING.md](../CONTRIBUTING.md) for the full pull request checklist.
