# Third-party notices

Luma Music is a fork of [Square](https://github.com/Lelonio/Square), © Lelonio and the Square contributors, licensed under the GNU General Public License, version 3 or later.

The Luma name, the Luma icon and the Luma-specific changes are © 2026 Umaiz Sufiyan, also licensed under the GPL-3.0-or-later. The full record of the rebrand and the retained upstream attribution is in [docs/UPSTREAM_ATTRIBUTION.md](docs/UPSTREAM_ATTRIBUTION.md).

Everything below is included in, vendored into, or required by the application. Nothing in this file replaces the terms of a component's own licence. Full texts are in [`LICENSES/`](LICENSES/); the same list is shown in the app under **Settings → About → Licences**.

## Licence texts included

| File | Licence |
| --- | --- |
| `LICENSES/GPL-3.0-or-later.txt` | GNU General Public License v3.0 or later — the project's own licence |
| `LICENSES/AGPL-3.0-or-later.txt` | GNU Affero General Public License v3.0 or later |
| `LICENSES/LGPL-2.1-or-later.txt` | GNU Lesser General Public License v2.1 or later |
| `LICENSES/MPL-2.0.txt` | Mozilla Public License 2.0 |
| `LICENSES/Apache-2.0.txt` | Apache License 2.0 |
| `LICENSES/MIT.txt` | MIT License |
| `LICENSES/ISC.txt` | ISC License |
| `LICENSES/OFL-1.1.txt` | SIL Open Font License 1.1 |
| `LICENSES/Unlicense.txt` | The Unlicense |

The root [`LICENSE`](LICENSE) file is the GPL-3.0 text. The project is distributed under the GPL-3.0-or-later.

## Android and Kotlin libraries — Apache-2.0

All of the following are Apache License 2.0:

- `androidx.compose:compose-bom` and the Compose artefacts it pins: `androidx.compose.ui:ui`, `ui-tooling`, `ui-tooling-preview`, `androidx.compose.material3:material3`, `androidx.compose.material:material-icons-extended`
- `androidx.core:core-ktx`, `androidx.activity:activity-compose`, `androidx.browser:browser`
- `androidx.lifecycle:lifecycle-runtime-compose`, `lifecycle-viewmodel-compose`
- `androidx.navigation:navigation-compose`, `androidx.palette:palette-ktx`
- `androidx.profileinstaller:profileinstaller`, `androidx.security:security-crypto`
- `androidx.javascriptengine:javascriptengine`
- `androidx.media3:media3-common`, `media3-exoplayer`, `media3-exoplayer-dash`, `media3-exoplayer-hls`, `media3-session`, `media3-ui`
- `org.jetbrains.kotlinx:kotlinx-coroutines-android`, `kotlinx-coroutines-guava`, `kotlinx-serialization-json`
- `com.squareup.okhttp3:okhttp`, `com.squareup.okhttp3:logging-interceptor`
- `com.squareup.retrofit2:retrofit`, `com.squareup.retrofit2:converter-kotlinx-serialization`
- `io.ktor:ktor-client-core`, `ktor-client-okhttp`, `ktor-client-content-negotiation`, `ktor-client-encoding`, `ktor-serialization-kotlinx-json`
- `io.coil-kt:coil-compose`
- `sh.calvin.reorderable:reorderable`
- `com.jakewharton.timber:timber`

`com.android.tools:desugar_jdk_libs_nio` is Apache-2.0; the OpenJDK library code it back-ports carries its own terms (GPL-2.0 with the Classpath Exception).

## Libraries with other licences

| Component | Licence | Where |
| --- | --- | --- |
| **librespot** (Spotify protocol, vendored Rust) | MIT | `source/native/vendor/librespot-*` |
| **Bungee** (time-stretching and pitch-shifting) | MPL-2.0 | `source/native/`, built by CMake |
| **AndroidLiquidGlass** (`io.github.kyant0:backdrop`, `io.github.kyant0:shapes`) | Apache-2.0 | the `ui/glass` package |
| **Phosphor Icons** (`com.adamglin:phosphor-icon`) | MIT | iconography throughout |
| **NewPipeExtractor** (`com.github.TeamNewPipe:NewPipeExtractor`) | GPL-3.0 | YouTube Music backend |
| **MetrolistExtractor** (`com.github.MetrolistGroup:MetrolistExtractor`) | GPL-3.0 | `source/innertube` module |
| **Spicy Lyrics** | **AGPL-3.0** | the lyrics animation, ported to Compose by [@donutnotnut](https://github.com/donutnotnut) |
| **Instrument Serif** | OFL-1.1 | `source/app/src/main/assets/licenses/InstrumentSerif-OFL.txt` |
| **yt-dlp ejs** solver scripts | Unlicense | `source/app/src/main/assets/ejs` |
| **meriyah** | ISC | bundled inside the ejs solver |
| **astring** | MIT | bundled inside the ejs solver |
| **org.brotli:dec** | MIT | Brotli decoding |
| **org.jellyfin.media3:media3-ffmpeg-decoder** | see the artefact | software decoding for the YouTube player; it wraps FFmpeg, which is LGPL-2.1-or-later (GPL-2.0-or-later in GPL builds) |

The Soloist runtime under `source/app/src/soloist/jniLibs` ships libraries from a Debian userland:

| Component | Licence |
| --- | --- |
| GNU C Library, modified for Soloist (as `source/soloist/README.md` describes) | LGPL-2.1-or-later |
| `libgcc_s`, `libatomic` | GPL-3.0 with the GCC Runtime Library Exception |

## Spotify and Google

Luma uses Spotify's and YouTube Music's services. Neither company endorses, sponsors or is affiliated with this project. "Spotify" is a trademark of Spotify AB; "YouTube", "YouTube Music" and "Google" are trademarks of Google LLC.

Optional Spotify Web Playback loads Spotify's official JavaScript SDK from Spotify's own servers at runtime. It is not bundled in the APK and is not redistributed here.

## What the GPL requires of a redistribution

If you redistribute Luma, in binary or in source:

1. Keep the copyright notices of Lelonio and of every third-party author listed above.
2. Keep the licence notices and this file.
3. Make the complete corresponding source of the version you distribute available under the GPL-3.0-or-later.
4. Do not impose further restrictions on recipients' exercise of the rights the GPL grants them.
5. Note that the Spicy Lyrics component is AGPL-3.0: modifications to it, and works combining with it, carry the AGPL's network-use obligation.

Nothing in this repository grants rights to the Spotify or YouTube trademarks, to their private APIs, or to any subscription you have not paid for.
