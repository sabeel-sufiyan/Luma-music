# Security policy

## Supported versions

Security fixes are applied to the latest published release and to `main`.

| Version | Supported |
| --- | --- |
| 1.0.x | Yes |
| Older builds or forks | No |

Luma Music has no server component. Reports about Spotify, YouTube, Google, or other third-party services should go to those providers, not to this project, unless the issue is in Luma's integration code.

## Reporting a vulnerability

**Do not open a public issue for a security problem.**

Use GitHub's private vulnerability reporting:

1. Open <https://github.com/sabeel-sufiyan/Luma-music/security/advisories/new>.
2. Describe the issue, the affected version, the Android version and device, and the steps to reproduce it.
3. Include the impact and any proof of concept. Redact tokens, account identifiers, and personal data.
4. If the form is unavailable, contact the maintainer privately through GitHub at [@sabeel-sufiyan](https://github.com/sabeel-sufiyan) and ask for a private channel. Do not include exploit details in a public message.

You should receive an acknowledgement within a reasonable time. This is a volunteer project, so response times vary. Please allow time for a fix before public disclosure.

## What to include

- A clear description of the vulnerability and its impact.
- The app version, build type, Android version, and device model.
- Reproduction steps, ideally minimal.
- Whether the issue requires a malicious file, a malicious network, a rooted device, a physical attacker, or a compromised dependency.
- Any relevant logs or traces, with secrets removed.

## Scope

In scope:

- The Android application in `source/app`.
- The native Rust core in `source/native`, including the JNI boundary.
- The signed-in YouTube Music module in `source/innertube`.
- Credential storage, token handling, and the OAuth flows.
- The update mechanism and release artifacts.
- The optional Spotify Web Playback bridge.
- Repository workflows that could publish or sign a malicious build.
- Dependencies where Luma's usage creates the vulnerability.

Out of scope:

- Vulnerabilities in Spotify's, Google's, or YouTube's services themselves.
- Issues that require a rooted device, a compromised operating system, or physical access, unless Luma makes the impact materially worse.
- Reports that only demonstrate a missing hardening header or a best-practice deviation with no exploit path.
- Social engineering, spam, or volumetric denial of service.
- The upstream Square project: report those to [Lelonio/Square](https://github.com/Lelonio/Square/security) unless the issue is introduced by Luma.

## Security model

Understanding the design helps separate a vulnerability from expected behaviour:

- **No Luma server.** Spotify and YouTube requests go directly from the phone to the provider. There is no backend that stores accounts, listening history, or tokens.
- **Credentials at rest.** Spotify and Google credentials are stored on the device in encrypted storage. They are not written to logs or exported in reports.
- **Diagnostics.** Reports are generated locally and shared only when the user chooses to send them. Account details are redacted, but review a report before posting it publicly.
- **No analytics or telemetry.** The app contains no analytics, crash-reporting, or advertising SDK.
- **Update trust.** The in-app updater downloads from this repository's GitHub Releases and hands the file to Android's installer. Android enforces signature continuity; a build signed with a different key cannot replace an installed one.
- **Release signing.** Release keys and their passwords are CI secrets. They are never committed. A release artifact is expected to be produced by the `Android Release` workflow.
- **Third-party code.** The app vendors librespot, NewPipeExtractor, MetrolistExtractor, Bungee, AndroidLiquidGlass, Spicy Lyrics, and other components. Their advisories are relevant; see [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

## Safe harbour

Good-faith security research that follows this policy will not be pursued or reported by the maintainer. Do not access other people's accounts, do not disrupt the service for others, and do not publish exploit details before a fix is available.

## After a report

The maintainer will:

1. Acknowledge the report and confirm scope.
2. Reproduce and assess the impact.
3. Prepare a fix on a private branch when appropriate.
4. Coordinate disclosure with the reporter.
5. Publish a GitHub security advisory and a release when a fix ships.
6. Credit the reporter unless they prefer to remain anonymous.

Thank you for helping keep Luma's users safe.
