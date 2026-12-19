<div align="center">

<img src="docs/banner.jpg" alt="Milkbeat" width="720">

**A music player for Android TV: your own files, network shares and streaming catalogs, with MilkDrop visuals behind every track.**

<a href="https://github.com/johnneerdael/Milkbeat/releases/latest">
  <img src="https://img.shields.io/github/v/release/johnneerdael/Milkbeat?style=for-the-badge&color=8355FB&label=Latest%20build">
</a>
<img src="https://img.shields.io/badge/Platform-Android_TV_8.0+-3DDC84?style=for-the-badge&logo=android&logoColor=white">
<a href="License">
  <img src="https://img.shields.io/badge/License-GPL_v3.0-blue?style=for-the-badge&logo=gnu-bash&logoColor=white">
</a>
<a href="#verifying-authenticity">
  <img src="https://img.shields.io/badge/Security-Verified_SHA--256-blue?style=for-the-badge&logo=security&logoColor=white">
</a>

</div>

---

Milkbeat plays music from your TV's storage, USB drives and network folders (SMB, WebDAV, SFTP
and NFS) without any plugin or account. Optional plugins add YouTube, Spotify, Beatport, SoundCloud,
Deezer and Eclipse, each as its own tab in the sidebar, and let one service's catalog play through another
service's audio. Behind the music runs [ProjectM TV](https://github.com/johnneerdael/ProjectM-TV),
a MilkDrop visualizer up to 4K, or the music video, or the cover. Everything is built for the remote.

> **Install on your TV with the Downloader app: code `7170062`**
>
> Install [*Downloader* by AFTVnews](https://play.google.com/store/apps/details?id=com.esaba.downloader&hl=en), enter **7170062** and install the APK. The code always points to
> the newest release. Details under [Install](#install).

<p align="center">
  <img src="docs/user-guide/images/hero-visualizer.jpg" alt="Now playing: a MilkDrop preset fills the screen behind the track's cover, artist and title" width="100%">
</p>

## User guide

Open **Library → All sources** to browse indexed folders alongside connected catalogs. **Library → Master Backup** exports a ZIP or a passphrase-protected file with SMB passwords. See [Library and backup](docs/user-guide/library.md#library) for restore limits.

**[johnneerdael.github.io/Milkbeat](https://johnneerdael.github.io/Milkbeat/)** is the illustrated
guide: installation, the music tabs, Search and Library, local and network folders, every plugin
and sign-in method, playback and radio, the visualizer, every Settings page and troubleshooting.

## Highlights

- **A tab per music service.** Every catalog you can use gets its own sidebar tab with its logo:
  YouTube as soon as the YouTube plugin is installed, the others once you are signed in. There is no
  metadata provider to choose any more, and Milkbeat opens on the tab you used last.
- **Your own music first.** Local folders, USB drives and SMB 2/3, WebDAV, SFTP and NFS (v3, 4.0,
  4.1) servers, read-only. Their tags build a **Local library** tab of genres, artists, releases,
  playlists, labels and years.
- **Catalog and audio are separate.** Every track tries your audio providers in your order, even
  a track from one of them, so YouTube above SoundCloud plays SoundCloud tracks from YouTube first.
  Providers left out of the order (Beatport by default) play only their own tracks. Spotify searches
  several providers at once but keeps your order. Recording identity is checked, so a
  cover, another remix or a short excerpt is rejected. Dated Tomorrowland sets also match by
  performer, festival and recording day in the title or description, with `TML` treated as Tomorrowland.
- **Every queue continues as a radio,** steered by YouTube Music's presets (Discover, Popular,
  Deep cuts, moods and decades) pinned above the queue. A queue from Spotify or another
  non-YouTube provider gets YouTube's radio for its first song, and local music seeds a radio
  too while the file keeps playing.
- **Visualizer, music video or artwork.** 9,606 MilkDrop presets from the ProjectM TV engine,
  reacting to Milkbeat's own audio, up to 4K with automatic resolution. Artwork uses the accepted
  audio provider's best available thumbnail, with the original catalog cover as a fallback.
- **Plugins that keep themselves current:** automatic plugin updates, with anything asking for
  new permissions waiting for your review.
- **Robust playback:** whole songs buffer ahead, failed streams resume the same recording, and
  silent output is detected and reconnected.

## A tour

<table>
  <tr>
    <td><img src="docs/user-guide/images/rail-music-tabs.png" alt="The sidebar with Beatport, Spotify, YouTube Music and Local library tabs above Search, Library and Settings"></td>
    <td><img src="docs/user-guide/images/local-library-home.png" alt="The Local library tab with genre chips, Recently added and Artists"></td>
  </tr>
  <tr>
    <td><img src="docs/user-guide/images/home-youtube.png" alt="YouTube Music Home with mood chips and Listen again"></td>
    <td><img src="docs/user-guide/images/home-beatport.png" alt="Beatport Home with genre chips, For You and the Top 100"></td>
  </tr>
  <tr>
    <td><img src="docs/user-guide/images/search-youtube-music.png" alt="Search with one chip per provider, filters and suggestions"></td>
    <td><img src="docs/user-guide/images/library-beatport.png" alt="Library with a chip for each signed-in account"></td>
  </tr>
  <tr>
    <td><img src="docs/user-guide/images/artist-page.png" alt="An artist page with portrait, Play, Shuffle, Mix and Subscribe, and Top songs"></td>
    <td><img src="docs/user-guide/images/album-page.png" alt="A YouTube Music album page with cover and buttons beside the numbered tracks"></td>
  </tr>
  <tr>
    <td><img src="docs/user-guide/images/player-controls-current.jpg" alt="Player controls over a MilkDrop preset"></td>
    <td><img src="docs/user-guide/images/queue-radio-presets.jpg" alt="The queue with YouTube Music's radio presets pinned above it"></td>
  </tr>
</table>

## Music tabs, Search and Library

| Tab | Appears |
| --- | --- |
| **YouTube** | As soon as the YouTube plugin is installed and enabled; sign-in is optional |
| **Spotify**, **Beatport**, **SoundCloud** | Once installed, enabled and signed in |
| **Local library** | Once a music folder is linked |

Signed out, the YouTube tab shows a line above its mood chips with **Sign in** and, in the stable
GitHub build, **Download MicroG-RE-TV**. A retired YouTube Music or YouTube Video plugin that is still
installed keeps working without updates; its tab and its Settings → Plugins page point to YouTube
(code **563**) with **Add YouTube**, and once YouTube is installed it holds the tab. Each tab shows that provider's own feed through Milkbeat's TV components and keeps its place while
you visit another. **Search** offers a chip per music tab, including Local library (the YouTube chip's Videos
filter finds music videos), each with only its own provider's filters and suggestions (Local library suggests only your recent searches). **Library** starts with a chip per signed-in
account, then Folders, History, Watch later and Playlists (app and provider playlists together,
including Liked songs). Pages opened from a tab, chip or page stay on their provider, the tab they
came from stays highlighted, and pressing it again returns to its first page.
[More in the guide](https://johnneerdael.github.io/Milkbeat/library/).

## Local and network folders

No plugin or streaming account is needed.

1. Open **Settings → Music folders**.
2. **Choose local folder** opens Milkbeat's D-pad browser for the TV's storage and USB drives.
   Storage access is asked for only then: a read-storage prompt on Android 10 and older, Android's
   all-files access settings on 11 and newer. **Use Android folder picker** grants one folder only.
3. For a NAS or computer, choose **Add SMB share**, **Add WebDAV server**, **Add SFTP server** or
   **Add NFS export**, fill in the server, select **Test access**, then **Save**.
4. Browse it under **Library → Folders**, or by tags in the **Local library** tab.

MP3, FLAC and M4A have been tested, including seeking and embedded artwork; other formats depend
on the device's codecs. The Local library index updates when sources change; **Rescan library**
scans on demand. SFTP asks you to confirm the server's key; NFS exports must allow non-privileged
ports. [Every field and requirement](https://johnneerdael.github.io/Milkbeat/folders/).

## Optional streaming plugins

Add **third-party plugins** in **Settings → Plugins** with their downloader codes:

<!-- plugin-codes:readme -->
| Third-party plugin | Downloader code | Original code, still supported |
| --- | --- | --- |
| Beatport | **393** | 102 |
| Spotify | **981** | 772 |
| SoundCloud | **089** | — |
| Deezer | **734** | — |
| Eclipse | **141** | — |
| YouTube | **563** | — |
<!-- /plugin-codes -->

A plugin download URL also works, including a supported Buzzheavier file page. Plugins are
distributed separately from Milkbeat releases, signature-checked and reviewed before installation.

| Plugin | Catalog | Audio | Video |
| --- | --- | --- | --- |
| YouTube | YouTube Music Home with mood chips, Search, artists, albums, playlists, library | YouTube streams, matching and radio | Music videos |
| Spotify | Home, Search, artists, albums, playlists, library | **None: use another audio provider** | — |
| Beatport | Catalog, genres, charts, artists, labels, library | Full streams with a streaming subscription | — |
| SoundCloud | Discover, Stream, Search, Artists, albums, playlists, Liked Songs, history | Available full tracks, matching and stations | — |
| Deezer | Home, Flow, Search, artists, albums, playlists, library | Account streams and matching | — |

**YouTube 0.1.6** (code **563**, plugin API 11) replaces the retired YouTube Music (728) and
YouTube Video (932) plugins; their codes no longer install anything. An installed copy keeps
working without updates until you remove it.
[Retired plugins](https://johnneerdael.github.io/Milkbeat/providers/#retired-plugins).

- **YouTube:** Home works signed out; signing in with the Google account in MicroG-RE-TV (below)
  personalizes Home, library and history.
- **Spotify:** sign in for your feed, playlists and library; playback comes from your audio providers. TVs without isolated WebView profiles offer a [computer browser sign-in fallback](https://johnneerdael.github.io/Milkbeat/providers/#spotify-sign-in-on-older-tv-webviews).
- **Beatport:** sign in for the catalog and library; Beatport's own full-length audio needs a
  streaming subscription, otherwise another provider can match the recording.
- **SoundCloud:** pair with a TV code from any phone. Full-track availability depends on the
  recording and your listening subscription. TV-paired accounts currently play clear HLS streams only.
- **Deezer:** sign in for Home, Flow and your library. Stream availability and FLAC/MP3 quality
  depend on the account and recording. Deezer 0.2.1 needs plugin API 9; update Milkbeat first. With
  plugin API 10 it fetches each track in one request, so songs no longer pause mid-play.
- **Eclipse:** lossless and Atmos audio from your Eclipse add-ons, plus an Eclipse music tab with
  the composed **For you** shelves (new releases, Daily Mixes with their tracks, album and artist
  shelves that open the add-on page, editorial playlists and stations), your Cloud playlists, Liked
  Songs, a Discover feed and a search across the approved add-ons. Sign in with the TV code at `eclipsemusic.app/tv`; Cloud is added from your account, and
  other add-ons are added under **Add-on links** from their own install links, each reviewed and
  approved on the TV before Milkbeat sends it anything. Atmos is requested only when the TV's output
  supports Dolby, and **Report Eclipse listening** (off by default) sends one history event per
  finished listen. Eclipse 0.6.0 needs plugin API 12; update Milkbeat first.

Under **Audio**, put providers in priority order and choose which ones play other services'
tracks; under **Video**, choose the video plugin. Every track follows the order, including tracks
from a provider in it. A provider switched off there plays only its own tracks, before the order;
Beatport starts that way. Spotify searches up to four providers at once and plays the
highest-ranked match. **Update plugins automatically** (on by default) installs new plugin versions at start and
every six hours; **Update all plugins** checks now. A plugin version that needs a newer Milkbeat is
not downloaded: Settings → Plugins says to update Milkbeat first and, in the GitHub build, opens the
app updater. Each plugin's details offer sign-in, play
reporting and **Index playlists**.
[Providers and sign-in](https://johnneerdael.github.io/Milkbeat/providers/).

Plugin API 11 adds a third way to sign in: **Sign in with your Google account**, for plugins that
offer it. It uses a Google account already in [MicroG-RE-TV](https://github.com/johnneerdael/MicroG-RE-TV),
which the stable GitHub build offers to install, or to update when it is older than 7.2.1.5. You pick
the MicroG account with the remote in the TV's account picker, using Android's standard picker
on affected Google TVs. Milkbeat starts MicroG itself for each request, since TCL TVs do not let
Android start it in the background. MicroG-RE-TV 7.2.1.5 and later grant Milkbeat its access without a
prompt. Milkbeat keeps only the account name; MicroG keeps the grants and tokens. It works in the
stable app (`nl.neerdael.milkbeat`) only, not in Preview or debug builds. The **YouTube** plugin
(downloader code **563**) signs in this way: YouTube Music for Home, search and radio, and YouTube for
playback. While it is signed out, its tab and its Settings → Plugins page offer **Download
MicroG-RE-TV** in the stable GitHub build: it installs the latest MicroG-RE-TV release, also over an
installed copy (keeping its account), then continues to the account picker. If Milkbeat may not
install apps yet, Android's permission setting opens first.

## Playback, queue and radio

**OK** in the full player shows the controls: audio level, seek bar, shuffle, previous,
play/pause, next, repeat, like, the view button, the mood mix (visualizer only) and the queue.

- **The mood mix** (visualizer view only) opens a panel beside the player: pick Energy, Brightness, Colour, Palette and other mood options to narrow the presets played, with live counts. It replaces the Settings preset mood collection while a selection is active.
- **The view button** steps through the visualizer, the matched music video (up to the TV's physical
  resolution, capped at 2160p, in a hardware-decoded codec) and the artwork. Milkbeat remembers your choice; video only loads when
  you pick it.
- **Prepared video playback:** API 7 providers can supply audio and optional picture metadata together. Switching views selects the video track in the existing Media3 presentation; it does not replace or seek the playing audio. Prepared network video buffers 30 seconds ahead of the current audio position (or the remaining track duration) while the visuals keep running with a loading indicator. Video appears only after that buffer is ready and its first frame has rendered; cancelling or a failed picture keeps the visuals. The indicator stops animating while paused or hidden. Video is offered only when the current presentation contains a supported video track. Older providers with separate progressive picture URLs remain audio-only unless they supply a prepared presentation. Lyrics are not fetched or displayed.
- **Audio quality:** with **Settings → Playback → Show audio quality** on, the controls name the
  source and what the player decodes, such as `Deezer · 1411 kb/s FLAC · 44.1 kHz / 16-bit`, for
  plugin streams, local files, network folders and downloads alike.
- **The queue** shows what is coming. Every queue continues as a radio; press Right on a track to
  reach the radio presets and switch the mix without losing your own tracks.
- **Queue preparation** matches the remaining queue one track at a time in playback order and
  caches matches.
- **Listening history:** compatible API 8 providers report qualified signed-in listens during playback, including long sets, while respecting the play-reporting setting and skipped sections.
- **Recovery:** about 16 MB of a stream buffers ahead. Failed links get one provider refresh; repeated media failures try the next configured audio provider for that track. Decoded PCM output that stalls for five seconds is reconnected up to twice.

[Playback, queue and radio](https://johnneerdael.github.io/Milkbeat/playback/).

## The visualizer

Milkbeat embeds the [ProjectM TV](https://johnneerdael.github.io/ProjectM-TV/) engine: 9,606
presets from Jason Fletcher's *Cream of the Crop* collection, fed by Milkbeat's own player (no
microphone or recording permission). Resolution is always automatic, following the frame-rate
target and live memory up to the panel's native size, including 4K. Settings → Visualizations
offers preset duration and beta moods (Chill, Normal, Intense), beat cuts, blank and slow preset
skipping, transition length and style, Native trails, frame rate, detail, diagnostics and a
timing offset. With the controls hidden, Left and Right change the preset.
**Last exit** shows saved native crash backtraces and Android exit reasons on the TV; reports stay in private app storage and are never uploaded automatically. **PowerVR framebuffer crashes are fixed from Milkbeat 1.0.13 (ProjectM core 2.3.56)**, confirmed on the affected Fire TV Stick 4K Max 2nd generation. The fix automatically covers supported Imagination/PowerVR TV devices. ProjectM's [device coverage and upgrade guidance](https://johnneerdael.github.io/ProjectM-Android/troubleshooting/#powervr-framebuffer-crashes-fixed-in-2356) also lists phone/tablet users of the engine; Milkbeat itself supports Android 8.0+ TV devices.
Use **Brightness limiter** in Visualizations settings to dim bright presets while leaving the playback controls readable.
[The visualizer in Milkbeat](https://johnneerdael.github.io/Milkbeat/visualizer/) gives the
overview; [ProjectM TV's guide](https://johnneerdael.github.io/ProjectM-TV/) covers every option in depth.

## Settings

| Category | Contains |
| --- | --- |
| **Plugins** | Audio priority, video provider, installed plugins and their details, automatic plugin updates, Add a plugin |
| **Music folders** | Local folder browser, Android folder picker, SMB, WebDAV, SFTP and NFS editors, Rescan library, saved sources |
| **Playback** | Background Play, Autoplay related videos, Subtitles, Skip Silence, Stable Voice, Ambient mode, Show audio quality, Debug playback logging |
| **Visualizations** | The ProjectM TV presets, transitions, picture quality, diagnostics, timing and crash troubleshooting settings |
| **About** | Version, automatic app updates (GitHub build), Changelog, GitHub and credits |

[Every setting with screenshots](https://johnneerdael.github.io/Milkbeat/settings/).

## Requirements and limits

- Android TV, Google TV or Fire TV on Android 8.0 (API 26) or newer. No touch or phone layout.
- Developed and tested on an Ugoos AM6 (Amlogic S922X, 32-bit) and an Ugoos AM9 Pro (64-bit,
  Android 14). The guide's current screenshots come from a 4K Smart TV Pro box on Android 14.
- The visualizer needs OpenGL ES 3.0 and is on by default with about 2 GB of RAM or more.
- Streaming plugins are third-party downloads; what they can play depends on each account,
  subscription and catalog. Matching cannot guarantee the same recording exists elsewhere.
- HLS, DRM, encrypted provider audio (plugin API 9 stream ciphers) and native SABR streams play but
  cannot be downloaded for offline use.
- Each provider decides how its audio is requested. Plugins built for plugin API 10 fetch a track in
  one request unless the provider asks for smaller ranges; older plugins keep Milkbeat's former
  512 KiB ranges.

## Install

| Method | How |
| --- | --- |
| **Downloader app** (Google TV, Fire TV, NVIDIA SHIELD) | Install [Downloader by AFTVnews](https://play.google.com/store/apps/details?id=com.esaba.downloader&hl=en) and enter code **`7170062`** |
| **Direct link** (always the latest build) | https://github.com/johnneerdael/Milkbeat/releases/latest/download/milkbeat-universal.apk |
| **All builds** | [Releases](https://github.com/johnneerdael/Milkbeat/releases): every successful `main` build is published with release notes |

Each release also has smaller per-ABI APKs (`milkbeat-arm64-v8a.apk`, `milkbeat-armeabi-v7a.apk`).
Installing a newer release over the existing app keeps data and sign-ins; the GitHub build can
update itself (Settings → About → Automatic updates). A separate **Milkbeat Preview** app for
testing upcoming playback changes installs next to the stable one; see the
[preview guide](https://johnneerdael.github.io/Milkbeat/preview-testing/).

**Coming from MusicViz?** Milkbeat is the same app under a new name and application ID
(`nl.neerdael.milkbeat`), so it installs next to MusicViz instead of over it. Sign in again in
Milkbeat, then uninstall MusicViz. Downloader code `4718521` and the old `musicviz-universal.apk`
link still work and now install Milkbeat.

## Verifying authenticity

Check the signing certificate of a downloaded APK with a tool such as
[AppVerifier](https://github.com/soupslurpr/AppVerifier).

**Milkbeat release certificate SHA-256 fingerprint:**
`FE:FB:39:D0:D5:F3:DF:3B:BB:D0:B7:CC:F7:FE:D7:16:A0:A1:3E:BD:17:AC:52:9B:0C:1A:8E:C3:C1:F7:A3:F8`

## Built on

Milkbeat is a fork of [Flow](https://github.com/A-EDev/Flow) by A-EDev, which laid the groundwork:
the player, YouTube and YouTube Music extraction, and the on-device recommendation engine.

It also builds on:

- **[projectM](https://github.com/projectM-visualizer/projectm)**, the visualizer, through
  [ProjectM TV](https://github.com/johnneerdael/ProjectM-TV), with presets from Jason Fletcher's
  *Cream of the Crop* collection (CC0)
- **[Metrolist](https://github.com/MetrolistGroup/Metrolist)**: the YouTube Music home, radio and
  mix behaviour the queue follows
- **[NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor)** and
  **[NewPipe](https://github.com/TeamNewPipe/NewPipe)**: YouTube data extraction
- **[PipePipe](https://codeberg.org/NullPointerException/PipePipe)** and its
  [developer docs](https://priveetee.github.io/Docs-PipePipe/): SABR and InnerTube playback
- **[LibreTube](https://github.com/LibreTube/LibreTube)**: SponsorBlock and DeArrow handling
- **[SmartTube](https://github.com/yuliskov/SmartTube)**: the TV Music, account and playback
  approach of the retired YouTube Video provider, and the pinned native SABR adaptation
- **[Media3 / ExoPlayer](https://github.com/androidx/media)**,
  **[Jetpack Compose](https://developer.android.com/jetpack/compose)** and
  **[Material Design 3](https://m3.material.io/)**

## License

Milkbeat is free software under the **GNU General Public License v3**: see [License](License).
See the license for the terms governing copying, modification and distribution.

Copyright © 2025-2026 A-EDev (Flow) · Copyright © 2026 John Neerdael (Milkbeat changes)
