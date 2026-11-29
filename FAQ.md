# Frequently asked questions

## General

### What is Luma Music?

Luma Music is a free, open-source Android music player with a Liquid Glass interface. It plays Spotify Premium, YouTube Music, and local audio files. It is a rebranded fork of [Square](https://github.com/Lelonio/Square) by Lelonio.

### Is Luma free?

Yes. Luma is licensed under GPL-3.0-or-later and has no ads, subscriptions, in-app purchases, or donation account. Do not send money to anyone claiming to represent Luma.

### Is Luma on the Play Store?

No. Releases are published on [GitHub](https://github.com/sabeel-sufiyan/Luma-music/releases). APKs from anywhere else are not official.

### Which Android versions are supported?

Android 8.0 (API 26) and newer. The app targets Android 15 (API 35).

### Which APK should I download?

Use `Luma-v<version>-arm64.apk` for almost all modern phones. Use `Luma-v<version>-universal.apk` if you are unsure or have a 32-bit ARM device. The release APKs do not include x86 or x86_64 libraries.

### Does Luma work on tablets and foldables?

It runs, but the interface is designed phone-first. Large-screen layouts are on the [roadmap](ROADMAP.md), not a finished feature.

### Why is the app called Luma?

Luma is the name of this fork. The upstream project is Square. The change is documented in [docs/UPSTREAM_ATTRIBUTION.md](docs/UPSTREAM_ATTRIBUTION.md).

## Spotify

### Do I need Spotify Premium?

Yes, for playback. A free account can sign in, but Spotify does not stream to this kind of client without Premium.

### Why do I need my own Spotify Client ID?

The native engine authenticates as librespot's shared client ID. Spotify's Web API quota for that ID is exhausted across all librespot-based clients, so search and account calls need an application you own. Luma walks you through creating one.

### What redirect URI do I register?

`http://127.0.0.1:5588/login`, exactly as shown in the app. A mismatch is the most common cause of a failed login.

### Does Spotify Connect work?

Yes, with the native Spotify engine. Luma appears as a device in the Spotify app, and playback can be transferred to it. The optional Web Playback fallback is not an external Connect target.

### What is the Web Playback fallback?

Some accounts have their audio keys refused by Spotify's native protocol. For those accounts, Luma can use Spotify's official Web Playback SDK in a WebView. It needs a separate Spotify developer application with the Web Playback SDK enabled. It does not support native effects, crossfade, or offline downloads. See [docs/WEB_PLAYBACK_SDK.md](docs/WEB_PLAYBACK_SDK.md).

### Why does Spotify stop or skip tracks?

Check Premium status, the Client ID, and the redirect URI first. If the problem persists, update Luma and attach a report from **Settings → About → Save a report** to a bug report. Provider-side changes can break playback until the engine is updated.

## YouTube Music

### Do I need a Google account?

No for public search and streams. Sign in to read your library, playlists, uploads, and channel. Signing in is optional.

### Why does YouTube Music sometimes fail to play?

YouTube changes its player and extraction frequently. Update to the latest release first. If it still fails, open a compatibility report with the video or track and a report file.

### Can I download YouTube Music tracks?

Yes, through the download feature. Availability depends on the track and the current extraction behaviour. Downloads are for personal offline use; respect the service's terms and your local law.

## Playback and features

### Does Luma have an equalizer?

Yes, a 10-band equalizer with preamp and presets, stored per audio output. It applies to the native Spotify, YouTube Music, and local engines. It does not apply to the Spotify Web Playback fallback.

### Does it support crossfade, speed, pitch, reverb, and karaoke?

Yes, on the native Spotify, YouTube Music, and local engines. The Web Playback fallback does not expose these effects.

### Are lyrics available?

Yes: synced and unsynced lyrics, karaoke highlighting, translation, pronunciation, credits, local `.lrc` files, and optional animated Spicy Lyrics. Online lyrics come from third-party providers; see [PRIVACY.md](PRIVACY.md).

### Does it work offline?

Local files and downloaded tracks play offline. Streaming, online lyrics, and artwork need a connection.

### Does it support Android Auto?

The app declares Android Auto media browsing. Real behaviour depends on the car head unit and the phone. Compatibility reports are welcome.

### Does it scrobble to Last.fm?

No. There is no built-in Last.fm or Discord integration.

### Does it support widgets?

Yes, several home-screen widget sizes, including a themed monochrome form.

## Data and privacy

### Is there analytics or telemetry?

No. There is no analytics, telemetry, advertising, or third-party crash-reporting SDK. See [PRIVACY.md](PRIVACY.md).

### Where are my credentials stored?

Spotify and Google credentials are stored on the device in encrypted storage backed by the Android Keystore. Android backup is disabled for the app.

### What does the report button send?

Nothing automatically. It creates a local file for you to review and share. Redact account details before posting it publicly.

### How do I delete my data?

Clear Luma's storage in Android settings or uninstall the app. To revoke service access, remove Luma from your Spotify and Google account settings.

## Installation and updates

### The APK will not install

Check that you allowed installs from the app you opened the APK from, that the file finished downloading, and that you are not trying to install over a build signed with a different key. A debug build cannot replace a release build.

### The in-app update will not install

Android requires the same signing key. If you installed a debug or unofficial build, uninstall it first, which deletes app data. Official releases from this repository share a key.

### Will updating delete my data?

An in-app update over the same signing key keeps app data. Uninstalling or clearing storage deletes it.

### Why does the updater check GitHub?

Luma has no update server. It reads the latest release from this repository's GitHub Releases and hands the APK to Android's installer. See [PRIVACY.md](PRIVACY.md).

## Development

### Can I build Luma myself?

Yes. The project is in `source/` and builds with the Gradle wrapper, JDK 17+, Android SDK 37, NDK 28.2.13676358, Rust, and cargo-ndk. See [docs/BUILDING.md](docs/BUILDING.md).

### Can I contribute?

Yes. Read [CONTRIBUTING.md](CONTRIBUTING.md) and the [Code of Conduct](CODE_OF_CONDUCT.md). Security issues must follow [SECURITY.md](SECURITY.md).

### Why are some dependencies fetched from JitPack?

NewPipeExtractor and MetrolistExtractor are published there. A build machine must be able to reach `jitpack.io`.

### There are no screenshots in the repository. Why?

Real device screenshots have not been captured yet. The project does not use fabricated or mock-up images to represent the app. See the [roadmap](ROADMAP.md).

## Still stuck?

Read [SUPPORT.md](SUPPORT.md) and [docs/TROUBLESHOOTING.md](docs/TROUBLESHOOTING.md), then open a report with enough detail to reproduce the problem.
