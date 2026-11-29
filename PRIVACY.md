# Privacy policy

**Effective date:** 2026-11-29  
**Applies to:** Luma Music for Android, version 1.0.0 and later

Luma Music is a local-first music player. There is no Luma account, no Luma server, and no advertising, analytics, telemetry, or crash-reporting service. Your library, settings, and credentials stay on your device except for the requests needed to play music and fetch metadata.

This policy describes what the app handles. Spotify, Google, YouTube, and the other services you use have their own privacy policies, which apply to the data they receive.

## Summary

- No Luma account and no Luma backend.
- No analytics, telemetry, advertising, or third-party crash-reporting SDK.
- Spotify and Google credentials are stored in encrypted storage on the device.
- Requests go directly from your phone to the relevant service.
- Diagnostic reports are generated locally and shared only when you choose to send them.
- Android backup is disabled for the app, so its data is not copied to Google's backup service.

## Data stored on your device

Luma stores the following locally:

- **Settings and preferences:** theme, glass profile, equalizer and effect settings, playback options, language, and similar choices.
- **Credentials:** Spotify access and refresh tokens, and YouTube Music account cookies, in `EncryptedSharedPreferences` backed by the Android Keystore.
- **Library cache:** catalogue responses and artwork cached to make browsing faster.
- **Downloads:** audio files you choose to download, in the app's storage.
- **Lyrics cache:** lyrics and timing data fetched for tracks you view.
- **Diagnostic data:** a small number of recent crash records and a rolling log, used only to build a report you can review and share.
- **Local lyrics:** `.lrc` files are read from a folder you select. Luma does not upload them.

You can remove all app data by clearing Luma's storage in Android settings or by uninstalling the app. Android backup is disabled, so the app's data is not included in Google's device backup.

## Network requests

Luma contacts a service only to provide a feature you are using. Depending on your configuration and actions, those services may include:

### Spotify

When you use Spotify, Luma communicates with Spotify's servers for authentication, playback, search, your library, playlists, and playback state. Spotify receives your account credentials, IP address, device and app information, and the tracks you play, subject to [Spotify's privacy policy](https://www.spotify.com/legal/privacy-policy/).

The native Spotify engine uses a vendored librespot implementation. Luma also uses the Spotify Web API for search, top tracks, devices, and playlist edits. Spotify Canvas and seek tables are fetched from Spotify's CDN.

### YouTube Music and Google

When you use YouTube Music, Luma contacts Google and YouTube endpoints for search, playback, metadata, and, if you sign in, your library. Google receives your IP address, device and app information, requests, and, when signed in, account data, subject to [Google's privacy policy](https://policies.google.com/privacy).

Anonymous search and streams work without a Google account. Signing in is optional.

### Lyrics providers

When lyrics are requested, Luma may send the track title, artist, album, and duration to one or more of:

- [LRCLIB](https://lrclib.net) (`lrclib.net`)
- [lyrics.ovh](https://api.lyrics.ovh)
- [Spicy Lyrics](https://spicylyrics.org) (`api.spicylyrics.org`)
- [BetterLyrics](https://lyrics-api.boidu.dev) (`lyrics-api.boidu.dev`)
- [Lossless](https://lossless.wtf) (`lyrics-api.binimum.org`)
- KuGou (`lyrics.kugou.com`)
- NetEase Cloud Music (`music.163.com`)
- the [AMLL TTML database](https://github.com/amll-dev/amll-ttml-db) on GitHub

These requests include a Luma User-Agent. They do not include your Spotify or Google credentials. If you enable translation, the lyric text is sent to Google Translate (`clients5.google.com`).

### Artwork and animated covers

Apple Music's public API (`amp-api.music.apple.com`) is used for animated artwork. Spotify's image CDN and YouTube's image CDN serve covers. These requests reveal your IP address to the respective CDN.

### YouTube enhancements

The YouTube backend may contact:

- [Return YouTube Dislike](https://returnyoutubedislike.com) with a video ID, to show dislike counts.
- [SponsorBlock](https://sponsor.ajay.app) with a video ID, when SponsorBlock is enabled, to skip non-music segments.

SponsorBlock is on by default for YouTube playback and can be turned off in settings.

### Updates

The in-app updater requests this repository's latest release from `api.github.com`, and downloads the APK from GitHub Releases. GitHub receives your IP address and request headers, subject to [GitHub's privacy statement](https://docs.github.com/site-policy/privacy-policies/github-privacy-statement).

### Downloads

Downloading a track from YouTube Music uses the YouTube endpoints needed to fetch the stream. Luma does not operate a download proxy.

## Permissions

Luma requests permissions only for features it provides:

- **Internet and network state:** streaming, metadata, lyrics, and updates.
- **Wake lock and foreground service:** keep playback and downloads running.
- **Notifications:** show playback and download notifications on Android 13+.
- **Read audio / read external storage:** find music on your device.
- **Request install packages:** install updates you approve.
- **Modify audio settings:** apply the reverb effect.

Luma does not request location, contacts, camera, microphone, calendar, SMS, or call permissions. It does not read your files beyond the audio library and the lyrics folder you select.

## Diagnostics and reports

Luma writes crash records and a short rolling log to its private app storage. When you choose **Settings → About → Save a report**, the app assembles a report for you to review and share. Account identifiers and tokens are redacted, but you should still review the file before posting it publicly. Reports are never uploaded automatically.

## Data sharing and sale

Luma does not sell, rent, or share personal data with advertisers or data brokers. There is no Luma-operated service that collects data. The only sharing is the direct request to a service required for a feature you use, as described above.

## Children

Luma is a general-purpose music player and is not directed at children under 13. It does not knowingly collect personal information from anyone, because it does not collect personal information at all.

## Your choices

- **Use local files only:** do not sign in to Spotify or YouTube Music and grant only the audio permission.
- **Avoid lyrics providers:** turn off online lyrics and use local `.lrc` files.
- **Turn off SponsorBlock:** disable it in YouTube playback settings.
- **Disable updates checks:** do not use the in-app updater; download releases manually.
- **Remove local data:** clear the app's storage or uninstall it.
- **Revoke access:** remove Luma's access from your Spotify account and your Google account.

## Changes to this policy

Material changes will be recorded in [CHANGELOG.md](CHANGELOG.md) and reflected here with a new effective date. Because the app has no server, a policy change cannot retroactively affect data that was never collected.

## Contact

Questions about this policy can be raised through [GitHub Discussions](https://github.com/sabeel-sufiyan/Luma-music/discussions) or a [GitHub issue](https://github.com/sabeel-sufiyan/Luma-music/issues/new/choose). Do not post credentials or personal data. Security issues should follow [SECURITY.md](SECURITY.md).

Technical implementation notes are in [docs/PRIVACY.md](docs/PRIVACY.md).
