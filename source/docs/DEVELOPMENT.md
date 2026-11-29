# Developing Luma

Everything about building Luma and finding your way around its code. For
what the app does and how to install it, see the [README](../README.md).

- [Working on this fork](#working-on-this-fork)
- [Architecture](#architecture)
- [Building](#building)
- [Signing a release build](#signing-a-release-build)
- [Notes for anyone reading the code](#notes-for-anyone-reading-the-code)

## Working on this fork

Luma is a fork of [Square](https://github.com/Lelonio/Square) with a new package
identity. Three couplings survive the rename and are easy to break:

1. **The package name is in the JNI symbol names.** `native/src/ffi.rs` exports
   84 functions named `Java_com_umaiz_luma_nativecore_NativeBridge_*`. That
   prefix is `com.umaiz.luma` with dots as underscores, plus the class path. Move
   `NativeBridge` to another package or class and every native call fails at
   runtime with `UnsatisfiedLinkError`, not at compile time.
2. **The library name is in three places.** `native/Cargo.toml` (`name`),
   `System.loadLibrary("lumacore")` in `NativeBridge.kt`, and
   `jniLibs.keepDebugSymbols` in `app/build.gradle.kts`. Change one without the
   others and the APK ships without its engine.
3. **The Web Playback bridge is named in JavaScript.** `WebSdkEngine.kt` calls
   `addJavascriptInterface(…, "LumaSdk")`; `app/src/main/assets/websdk/player.html`
   calls `LumaSdk.event(…)`. A mismatch breaks Spotify Web Playback silently —
   the WebView simply throws in its console.

`app/src/dev` is a second source set, not a flavour: it holds `SetupPreview` and
`SoloistProbe`, the screens and broadcasts used while working on setup flows.
Build it with `:app:assembleDev`.

## Architecture

```
┌───────────────────────────────────────────────────────────┐
│ Compose UI                                                │
├───────────────────────────────────────────────────────────┤
│ MediaController ──► MediaSession                          │  notification, lock screen, Bluetooth
├───────────────────────────────────────────────────────────┤
│ PlaybackService                                           │  foreground service, owns the player
├───────────────────────────────────────────────────────────┤
│ MusicBackend            selected once, swapped on change  │
├──────────────────────────┬────────────────────────────────┤
│ SpotifyBackend           │ YouTubeBackend                 │
│   LibrespotPlayer        │   ExoPlayer                    │
│     : SimpleBasePlayer   │     + YouTubeStreamResolver    │
├─────────────────┬────────┼──────────────────┬─────────────┤
│ Web API (HTTPS) │ JNI ──►│ NewPipeExtractor │ innertube   │
│ search, top     │ libsq… │ search, streams  │ the account │
│ tracks, devices │ libre… │ anonymous        │ library     │
└─────────────────┴────────┴──────────────────┴─────────────┘
```

Spotify plays through [librespot](https://github.com/librespot-org/librespot):
audio is streamed in-process by a native Rust core, reached over JNI. YouTube
Music plays through ExoPlayer.

`MusicBackend` is the seam: every catalogue read and the `Player` itself come
from it, so no screen has to know which service is answering. A backend that
cannot do something, as YouTube Music has no Connect device list, returns the
empty value rather than throwing, and that is what keeps one UI usable on both.

On the YouTube side the split is by what needs an account, not by preference.
Search, trending and stream URLs are public and go through NewPipeExtractor,
which is why the app works before anyone signs in and for anyone who never does.
The library is the account's own, so it goes through the vendored
[`innertube/`](../innertube/) module with the session cookie attached.

On the Spotify side the catalogue comes from the access point
(`native/src/catalog.rs`), not from `api.spotify.com`: the Web API meters
requests per application, and there is no streaming endpoint there at all. The
Web API is used only where the access point has nothing to offer: search, the
account's top tracks, the Connect device list and editing playlists. That is why
Luma asks you to register an application of your own.

The player keeps no copy of the engine's state: `LibrespotPlayer` reports only
what the engine has confirmed by event. That is why the seek bar never runs
ahead of the audio.

## Building

Requirements:

- Android Studio with SDK platform 35 and **NDK 28.2.13676358**
- Rust ≥ 1.86 with the Android targets
- `cargo-ndk`

```bash
rustup target add aarch64-linux-android armv7-linux-androideabi x86_64-linux-android
cargo install cargo-ndk
sdkmanager --install "ndk;28.2.13676358"
```

Then:

```bash
./gradlew :app:assembleDebug
```

The `cargoBuild` task cross-compiles the core and copies the `.so` files into
`app/src/main/jniLibs`. To iterate faster, cut `nativeAbis` in
`app/build.gradle.kts` down to `arm64-v8a`.

## Signing a release build

The release build is signed with a real key when `keystore.properties` exists
beside the project, and with the debug key otherwise. The file and the keystore
are both ignored by git and must stay that way.

```bash
keytool -genkey -v -keystore luma-release.jks -keyalg RSA \
        -keysize 2048 -validity 10000 -alias square
```

```properties
# keystore.properties, never commit this
storeFile=luma-release.jks
storePassword=…
keyAlias=square
keyPassword=…
```

## Notes for anyone reading the code

**`librespot-core` is patched.** A local copy under `native/vendor/`, wired in
with `[patch.crates-io]`. Five changes: the advertised OS is pinned to
`"linux"` so it agrees with the desktop client id, Mercury gained POST and
header fields so listening events can be posted, the session carries a language
so artwork comes back in it, a non-premium account no longer exits the process,
and audio keys are retried, remembered and their refusals reported. All five are explained in
[native/vendor/README.md](../native/vendor/README.md).

**OAuth uses the keymaster client id on a fixed port.** The redirect has to be
exactly `http://127.0.0.1:5588/login`, the only one registered for that id, and
the socket must be bound to the IPv4 loopback explicitly: on Android
`InetAddress.getLoopbackAddress()` answers `::1` and the browser then fails the
redirect with `ERR_CONNECTION_REFUSED`.

**`MediaSession.Callback` is not optional.** A session never hands a
controller's `MediaItem`s to the player directly; it asks the app to resolve
them first, and the default implementation rejects every item without a
playable URI. Ours carry only a `mediaId`, so without `onAddMediaItems` the call
vanishes silently.

**Do not rebuild the playlist in `getState()`.** It runs on every
`invalidateState`, which includes each position update: rebuilding dozens of
`MediaItemData` twice a second makes enough garbage to be heard as stuttering.
The list is cached and dropped only when the queue actually changes.

**Keep NewPipeExtractor current.** YouTube breaks extraction deliberately and
often, and a version a few months stale does not fail loudly: v0.24.6 still
searched fine while every stream answered "The page needs to be reloaded". If
YouTube playback stops working and search does not, bump that version first.

**`vergen` is pinned to 9.0.6.** `librespot-core` 0.8.0's build script does not
compile against 9.1.0, a semver-compatible bump that changed the `Add` trait.
The pin lives in `native/Cargo.lock`.

**Token refresh is serialised.** `TokenStore.validAccessToken()` takes a mutex
before refreshing. Spotify rotates refresh tokens, so without it two parallel
requests around expiry would each refresh and the loser would save a token that
is already dead. It is the bug behind the random logouts in most other clients.
