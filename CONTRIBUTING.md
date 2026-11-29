# Contributing to Luma Music

Thanks for considering a contribution. Luma Music is an open-source Android music player and a fork of [Square](https://github.com/Lelonio/Square). Bug reports, fixes, translations, and well-scoped features are welcome.

By participating, you agree to follow the [Code of Conduct](CODE_OF_CONDUCT.md). Security issues must follow [SECURITY.md](SECURITY.md), not the public issue tracker.

## Ways to contribute

- **Report a bug.** Use the [bug report form](https://github.com/sabeel-sufiyan/Luma-music/issues/new/choose). Include the app version, Android version, device model, the affected provider, and exact reproduction steps.
- **Suggest a feature.** Use the feature request or UI/UX form. Explain the problem first, then the proposed behaviour.
- **Report compatibility.** Use the compatibility form for a device, car head unit, Bluetooth stack, or provider problem.
- **Improve translations.** Translation files live under `source/app/src/main/res/values-*/strings.xml`. Keep placeholders, markup, and formatting intact.
- **Send a pull request.** Fixes, tests, documentation, and focused improvements are all useful.
- **Ask a question.** Use [Discussions](https://github.com/sabeel-sufiyan/Luma-music/discussions) rather than opening an issue.

## Before you start

- Search existing issues and discussions. Duplicates cost maintainer time.
- For a large feature or a behavioural change, open an issue or discussion first so the approach can be agreed before code is written.
- Do not report Spotify or YouTube account problems that are really service outages. Check the service's own status first.
- Never post tokens, cookies, Client IDs, keystores, or personal account data in an issue. Redact logs and screenshots.

## Development environment

The project is built from the `source/` directory. The root of the repository is the documentation and distribution root, not a Gradle project.

| Requirement | Version |
| --- | --- |
| JDK | 17 or newer (CI uses 21) |
| Android SDK platform | `platforms;android-37.0` |
| Build Tools | 36.0.0 |
| NDK | 28.2.13676358 |
| CMake | 3.22.1 |
| Rust | stable with `aarch64-linux-android` and `armv7-linux-androideabi` |
| cargo-ndk | 4.1.2 |
| Gradle | 9.3.0 through the wrapper |

```bash
rustup target add aarch64-linux-android armv7-linux-androideabi
cargo install cargo-ndk --version 4.1.2 --locked
```

Open `source/` in Android Studio, or use the command line. Two dependencies come from JitPack, so the build machine must reach `jitpack.io`.

Full setup and troubleshooting: [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md) and [docs/BUILDING.md](docs/BUILDING.md).

## Building and testing

```bash
cd source
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
```

The debug APK is written to `source/app/build/outputs/apk/debug/`. The default build targets `arm64-v8a`.

For a release build with all supported ABIs:

```bash
./gradlew :app:assembleRelease -Pluma.allAbis=true
```

A release build needs a keystore. See [docs/BUILDING.md](docs/BUILDING.md); never commit a keystore or its passwords.

There is no separate `cargo build` step. The Rust core and Bungee are compiled by Gradle through `cargo-ndk` and CMake.

## Code guidelines

- **Kotlin and Compose:** follow the style of the surrounding file. Keep composables small and state hoisted where the existing code does so.
- **No new dependencies without a reason.** Check the licence first; Luma ships under GPL-3.0-or-later and must remain redistributable.
- **No analytics, telemetry, crash-reporting SDKs, or advertising.** This is a project invariant, not a preference.
- **Preserve attribution.** Do not remove upstream copyright headers or third-party notices.
- **Respect the backend seam.** Catalogue reads and playback go through `MusicBackend`; do not call a provider directly from UI code.
- **State honesty.** The native Spotify engine reports only confirmed state. Do not replace event-driven state with optimistic timers.
- **Permissions:** add a permission only when a feature needs it, and update `docs/PERMISSIONS.md` and the privacy documentation.
- **Strings:** put user-facing text in `strings.xml`; do not hard-code English in composables.
- **Comments:** explain why, not what. Match the existing density.

### Native code

`source/native` contains the Rust JNI core and vendored librespot. Changes there affect the Spotify engine and can break the JNI contract. Keep symbol names aligned with `com.umaiz.luma` and test on a real ARM device. The native library is named `lumacore`.

### Web Playback

The optional Spotify Web Playback path spans `WebSdkEngine.kt`, `assets/websdk/player.html`, and the Media3 adapter. It is loaded only when the native engine refuses audio keys. Changes must be checked against the SDK contract in [docs/WEB_PLAYBACK_SDK.md](docs/WEB_PLAYBACK_SDK.md).

## Commit messages

Use the existing conventional style, with an imperative summary:

```text
fix: keep the seek bar aligned after a Spotify reconnect
docs: document the manual release workflow
feat(settings): add a per-output equalizer preset
```

Keep commits focused. Do not mix formatting-only changes with behaviour changes. Do not commit generated files, APKs, keystores, or local SDK paths.

## Pull requests

Before opening a pull request:

1. Rebase or merge the latest `main`.
2. Run `./gradlew :app:testDebugUnitTest` and `./gradlew :app:assembleDebug` from `source/`.
3. Test the affected flow on a device or emulator where possible. State what you tested and what you did not.
4. Update documentation when behaviour, settings, permissions, or build steps change.
5. Check that no secrets, tokens, keystores, or personal data are included.
6. Fill in the pull request template, including the licence confirmation.

A pull request is more likely to be merged when it is small, explained, tested, and limited to one concern. Screenshots or recordings are welcome for interface changes; use real captures, not mock-ups presented as real.

## Licensing of contributions

Luma Music is licensed under the GPL-3.0-or-later. By submitting a contribution, you confirm that:

- you wrote the contribution, or have the right to submit it under the project's licence;
- you have not copied code from a project whose licence is incompatible with GPL-3.0-or-later;
- you understand that the contribution is distributed under the same licence as the project, without a separate contributor licence agreement.

If your change touches a component with a different licence — for example the AGPL-3.0 Spicy Lyrics port, the MPL-2.0 Bungee integration, or an Apache-2.0 library — keep that component's notices and terms intact.

## Documentation

Documentation lives at the root and in `docs/`. Use the existing structure rather than adding a parallel set of files. Relative links must resolve from the file that contains them.

Repository-level checks:

```bash
python3 scripts/check_docs.py
```

The documentation workflow runs the same check on pushes and pull requests.

## Review and response

This is a volunteer project. Reviews are best-effort; a polite ping after a week or two is fine. A pull request may be closed if it is stale, out of scope, or conflicts with the project's direction, but the reasoning will be explained when possible.

## Questions

If anything here is unclear, open a discussion or ask in the pull request. Do not open a public issue for a security problem.
