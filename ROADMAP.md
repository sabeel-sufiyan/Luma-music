# Roadmap

This roadmap records direction, not commitments. Items may change, slip, or be dropped. There are no promised dates. The issue tracker and pull requests are the source of truth for what is actively being worked on.

## Completed

- **v1.0.0 release.** Rebranded fork of Square with the Liquid Glass interface, Spotify, YouTube Music, and local playback.
- **Playback foundation.** Native Spotify engine, YouTube Music backend, local library, queue and effects, per-output equalizer, lyrics, downloads, widgets, Android Auto declaration, and the optional Spotify Web Playback fallback.
- **Release pipeline.** CI for unit tests and debug builds, plus a signed release workflow that publishes APKs and checksums.
- **Repository modernization.** Root documentation, community files, issue forms, licence consolidation, and link corrections.

## In progress

- **Documentation accuracy.** Keeping setup, build, playback, privacy, and troubleshooting pages aligned with the code.
- **Screenshots.** Capturing real device screenshots for the README and documentation. None are fabricated or mocked up.
- **Issue triage.** Reproducing reports and labelling them consistently.
- **Dependency and provider maintenance.** Tracking Spotify, YouTube, and library changes that affect playback.

## Planned or under consideration

These are candidates, not scheduled work:

- **Accessibility audit.** TalkBack labels, touch target sizes, contrast in glass surfaces, and reduced-motion behaviour.
- **Localization.** Reviewing existing translations and adding languages where there are maintainers willing to review them.
- **Large-screen layouts.** Tablets, foldables, and landscape layouts beyond the current phone-first design.
- **Android Auto validation.** Broader testing across head units and media browsing behaviour.
- **Device compatibility matrix.** Documenting known-good and known-problematic devices, Bluetooth stacks, and Android skins.
- **Test coverage.** More unit tests around queue state, playback reconciliation, downloads, and preference migration.
- **Build reproducibility.** Documenting a deterministic toolchain and verifying release artifacts against it.
- **Release notes.** Generating per-release notes from the changelog instead of a fixed string.
- **Documentation site.** A static render of `docs/` if the Markdown set outgrows GitHub's viewer.

## Out of scope

- Advertising, analytics, telemetry, or a paid tier.
- A Luma account or a Luma-operated backend.
- Bypassing Spotify Premium, YouTube restrictions, or provider terms.
- Supporting modified builds or unofficial APKs.
- Windows, iOS, or desktop clients.

## How to influence the roadmap

Open a feature request with the problem you are trying to solve, or comment on an existing issue. Concrete use cases and offers to help carry more weight than a one-line request. See [CONTRIBUTING.md](CONTRIBUTING.md) and [SUPPORT.md](SUPPORT.md).
