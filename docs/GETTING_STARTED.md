# Getting started

This page takes you from a fresh install to playing music. It assumes the app is already installed; if not, read [INSTALLATION.md](INSTALLATION.md) first.

## First launch: choose a source

Luma asks where your music comes from before anything else:

- **Spotify** — search, your library, and playback. Playback needs Premium and a Spotify developer application you own.
- **YouTube Music** — public search and streams work anonymously; signing in adds your library, playlists, and uploads.

The choice determines the setup that follows and can be changed later in settings. Local files are available alongside either choice, so this question is about the streaming backend, not about whether you can play files on the phone.

If you pick Spotify, the welcome guide opens. It covers the Premium account, the login, the redirect URI, and the Client ID. Every step can be skipped and completed later from **Settings → Account**. If you pick YouTube Music, the Spotify-specific guide is skipped.

## Spotify setup

Spotify playback uses a native engine, not the Spotify app. You need:

1. A **Spotify Premium** account. A free account can sign in but cannot stream.
2. A **Spotify developer application** whose Client ID you paste into Luma.
3. The redirect URI `http://127.0.0.1:5588/login` registered exactly in that application.

The guide links to the Spotify developer dashboard and shows the redirect URI with a copy button. In the dashboard:

1. Sign in with the Spotify account you will use in Luma.
2. Create an application. The name and description are up to you; they are only shown on the consent screen.
3. Add `http://127.0.0.1:5588/login` as a redirect URI.
4. Enable the Web API, and accept the developer terms.
5. Copy the **Client ID**. Do not copy the client secret; Luma does not use it and it must never be pasted into an app.

Return to Luma, paste the Client ID, and connect. The browser opens Spotify's consent page. Approve it and the browser returns to Luma.

### Optional: choose the Spotify engine

The default engine is **librespot**, a vendored implementation that needs nothing beyond the steps above. On ARM64 devices the guide also offers **Soloist**, Spotify's own Linux player, run inside the app. Soloist needs a key, a download from Spotify, and a sign-in from the Spotify app; it is optional and can be set up later under **Settings → Playback → Engine**. librespot remains the fallback and handles downloads.

If Spotify refuses your account's audio keys, the optional Web Playback fallback may help. It needs a second developer application with the Web Playback SDK enabled. See [WEB_PLAYBACK_SDK.md](WEB_PLAYBACK_SDK.md).

## YouTube Music setup

Public search and playback work without an account. To read your library:

1. Open **Settings → Account**.
2. Choose to sign in to YouTube Music.
3. Complete Google's sign-in in the in-app browser.
4. Return to Luma; the library refreshes.

Signing in is optional. If Google expires the session, pages continue anonymously and Luma offers to sign in again. YouTube extraction changes often; keep the app updated.

## Local files

Luma reads the device's music through Android's MediaStore.

1. Grant the audio read permission when prompted. On Android 13 and newer this is the audio permission; on older versions it is storage access.
2. Make sure the files are indexed. A file copied to the phone is normally indexed by the system within a few minutes, or after a reboot or media scan.
3. Open the local library from the source or library screen.

Luma does not scan arbitrary folders. If a file is not in the system media index, it will not appear. Local files play alongside the streaming backend rather than replacing it.

## The main screens

- **Home** — recent listening, mixes, new releases from followed artists, and shortcuts into the library.
- **Search** — search the selected backend, with history.
- **Library** — playlists, albums, artists, liked songs, downloads, and local music, depending on the backend.
- **Player** — artwork, queue, lyrics, and the playback controls. Open it from the mini player.
- **Settings** — account, playback, downloads, appearance, lyrics, and about.

Playback continues in the background. Use the notification, lock-screen controls, Bluetooth controls, or a connected car to control it.

## Playing something

1. Pick a track, album, or playlist.
2. Use the play button, or tap a track row.
3. Open the player for the queue, lyrics, equalizer, effects, and sleep timer.
4. Long-press or use the overflow menu on a track for actions such as download, queue, like, and go to album or artist.

The queue, shuffle, and repeat controls are in the player. Crossfade and effects are in **Settings → Playback**.

## Downloads and offline

Downloading is available from supported tracks. Downloads are stored in the app's storage and appear in the downloads section. Local files are already offline.

Offline mode, when enabled, limits playback to what is on the phone. The Spotify Web Playback fallback does not support downloads.

## Updating

Luma checks this repository's GitHub Releases from **Settings → About**. An update downloads the matching APK and opens Android's installer. Android refuses an update signed with a different key, so keep official builds from this repository.

There is no Play Store listing. See [INSTALLATION.md](INSTALLATION.md) for manual updates and verification.

## Where to go next

- [FEATURES.md](FEATURES.md) — everything the app can do.
- [PLAYBACK.md](PLAYBACK.md) — how the engines differ and what each supports.
- [THEMING.md](THEMING.md) and [CUSTOMIZATION.md](CUSTOMIZATION.md) — make it yours.
- [TROUBLESHOOTING.md](TROUBLESHOOTING.md) — when something does not work.
- [PRIVACY.md](PRIVACY.md) — what leaves the phone and when.
