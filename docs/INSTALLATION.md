# Installation

Luma is distributed as an APK through GitHub Releases. There is no Play Store listing, no F-Droid listing, and no official download page other than the release page.

## Choose the right APK

Each release attaches two APKs and a checksum file:

| Asset | Use it when |
| --- | --- |
| `Luma-v<version>-arm64.apk` | Your phone is a normal 64-bit ARM device. This is the right choice for almost everyone. |
| `Luma-v<version>-universal.apk` | You are unsure, or you have a 32-bit ARM device. It contains both ARM64 and 32-bit ARM libraries. |
| `SHA256SUMS.txt` | Verify either download. It contains both hashes. |

The release APKs do not include x86 or x86_64 libraries, so they do not run on a standard x86 Android emulator.

The current published version is **v1.0.0**. Always take the latest release from:

<https://github.com/sabeel-sufiyan/Luma-music/releases/latest>

## Verify the download

Verifying is optional but recommended, especially on a slow or public connection.

### Linux

```bash
sha256sum Luma-v1.0.0-arm64.apk
sha256sum -c SHA256SUMS.txt
```

Place the APK and `SHA256SUMS.txt` in the same directory for the second command.

### macOS

```bash
shasum -a 256 Luma-v1.0.0-arm64.apk
```

Compare the output with the matching line in `SHA256SUMS.txt`.

### Windows

```powershell
Get-FileHash .\Luma-v1.0.0-arm64.apk -Algorithm SHA256
```

Or, with `certutil`:

```cmd
certutil -hashfile Luma-v1.0.0-arm64.apk SHA256
```

If the hash does not match, delete the file and download it again from the release page. Do not install a mismatched APK.

## Install

1. Download the APK to the phone. Installing directly from the phone is simpler than transferring from a computer.
2. Open the downloaded file from your browser's downloads list or a file manager.
3. Android may say that installs from this source are not allowed. Open the prompt and allow installs for that browser or file manager for this one installation. On Android 8–11 the setting is under **Install unknown apps**; the exact wording varies by manufacturer.
4. Confirm the install.
5. Open Luma and follow [GETTING_STARTED.md](GETTING_STARTED.md).

Luma requests permissions as features need them. You can decline the notification permission and still play music, but playback and download notifications will be missing. The audio permission is required for local files.

## Updating

### In-app

Open **Settings → About** and use the update row. Luma checks the latest GitHub release, downloads the matching APK, and opens Android's installer. You still confirm the install.

Android requires an update to be signed with the same key as the installed app. Official releases from this repository share a key. A debug build, a locally built release with your own key, or an APK from another source cannot update an official install and vice versa.

### Manual

Download the new APK and install it over the old one. Do not uninstall first if you want to keep app data. If Android refuses the update, the signing keys differ; the only way forward is to uninstall, which deletes app data, and install the new build.

### Data across updates

An update over the same signing key keeps settings, credentials, downloads, and caches. Uninstalling or clearing storage removes them. Android backup is disabled, so there is no cloud copy to restore.

## Uninstalling

Uninstall Luma like any other app. This removes its settings, encrypted credentials, downloads, caches, and local reports. To revoke service access as well, remove Luma from your Spotify and Google account settings.

## Troubleshooting installation

| Symptom | Likely cause |
| --- | --- |
| “App not installed” | Corrupt download, incompatible architecture, or an existing install signed with a different key. |
| “There was a problem parsing the package” | The download is incomplete or the file is not an APK. Download it again. |
| Install blocked | The browser or file manager lacks permission to install unknown apps. |
| Update refuses to install | Signature mismatch. Uninstall the old build, which deletes data, then install the official release. |
| App opens and closes immediately | The device or ABI is unsupported, or a native library is missing. Check that you used the arm64 or universal APK, and report the crash with a report file. |
| No local music | The audio permission is denied or the files are not indexed by MediaStore. |

More in [TROUBLESHOOTING.md](TROUBLESHOOTING.md).

## What is not an official build

- An APK from a third-party APK mirror.
- A build you made yourself with a different signing key.
- A modified build from another fork.
- A file sent to you by someone claiming to represent Luma.

Luma has no donation account. Do not pay anyone for an APK.
