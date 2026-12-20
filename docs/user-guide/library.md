# Music tabs, Search and Library

Milkbeat has no "metadata provider" setting any more. Instead, every music catalog you can use appears in the sidebar as its own tab, and Search and Library offer one chip per provider; a provider that has no search at the moment — Eclipse without Pulsar or Gravity connected — is left out of Search rather than shown and failing. Whatever you open from a tab, chip or page stays on the provider it came from.

## A tab per music service

![The expanded sidebar with Beatport, Spotify, YouTube Music and Local library tabs](images/rail-music-tabs.png)

| Tab | When it appears |
| --- | --- |
| **YouTube** | As soon as the YouTube plugin is installed and enabled, also signed out. A retired YouTube Music or YouTube Video plugin still gets the tab while YouTube is not installed |
| **Spotify**, **Beatport**, **SoundCloud** | Once the plugin is installed, enabled and signed in |
| **Local library** | Once at least one music folder is linked |
| **Music** | Only while none of the above exists; it offers to add a plugin or a music folder |

Each tab is marked with the service's logo and named after the service, so the YouTube tab and its Search and Library chips read **YouTube** whichever YouTube plugin provides them. It shows that provider's own feed, laid out with Milkbeat's TV components; the provider decides which shelves appear. A tab keeps its scroll position and filters while you visit another, and Milkbeat starts on the music tab you used last. A page opened from a tab keeps that tab highlighted; pressing the highlighted tab returns to its first page. Search and Library keep a page you opened while you visit another tab, while the music tabs always return to their own feed. Signing out of a provider or disabling its plugin removes its tab. Your [audio providers](providers.md#set-audio-priority) handle playback independently of the tab you browse.

=== "YouTube"

    ![YouTube Music Home with mood chips and the Listen again shelf](images/home-youtube.png)

    The YouTube plugin shows YouTube Music Home: mood chips such as Workout, Energize and Relax, Quick picks, albums, mixes, playlists, artist portraits and music-video cards follow the YouTube Music feed. A signed-in account gets personalized shelves such as **Listen again**; anonymous browsing works too. While you are not signed in, a line above the mood chips offers **Sign in** and, in the stable GitHub build, **Download MicroG-RE-TV** ([Sign in](providers.md#sign-in)). A retired YouTube Music or YouTube Video plugin shows a line saying YouTube replaces it, with **Add YouTube** ([Retired plugins](providers.md#retired-plugins)).

=== "Spotify"

    ![Spotify Home with Jump back in and Your top mixes](images/home-spotify.png)

    Spotify supplies its Home shelves (Jump back in, top mixes, radios, recommendations), artists, albums and playlists. It has no audio of its own: playback comes from your audio providers.

=== "Beatport"

    ![Beatport Home with genre chips, For You and the Top 100](images/home-beatport.png)

    Genre chips, For You recommendations, the Beatport Top 100, charts and releases. Artist and label pages use the same catalog layout. Full-length audio from Beatport needs a streaming subscription.

=== "SoundCloud"

    SoundCloud Home offers **Discover** shelves for the signed-in account and a separate **Stream** activity feed, with mixes, stations, playlists, albums and artist portraits. Its library includes playlists, albums, **Artists** (the accounts you follow), Liked Songs and history.

## Local library

![The Local library tab with genre chips, Recently added and Artists](images/local-library-home.png)

The **Local library** tab is built from the tags in your [music folders](folders.md). It opens with your genres as chips, then **Recently added**, **Artists**, **Releases**, **Playlists**, **Labels** and **Years**. Picking a genre chip filters every shelf below it. The index is rescanned when your sources change and when Milkbeat starts with an index more than six hours old; **Rescan library** under Settings → Music folders [scans on demand](folders.md#the-local-library-index).

<div class="mb-pair" markdown>
![Local library artists](images/local-library-artists.png)
![A local artist page with track and release counts, Play and Shuffle](images/local-library-artist.png)
</div>

Artist, release, label, year and genre pages list their tracks with tagged BPM where present. Selecting a track plays that track and then its radio; **Play** and **Shuffle** queue the whole page.

![A local release page with its cover, year and tracks](images/local-library-album.png)

## Search

![Search with Beatport, Spotify, YouTube Music and Local library chips](images/search-chips.png)

Search shows a chip for each music tab that can search, including **Local library**. There is no separate video search: the YouTube chip's **Videos** filter finds music videos. It starts on the chip of the music tab you used last. Only the chip on screen searches, so switching chips searches that provider for the same text.

Each provider brings its own filter chips and suggestions, and a chip only ever shows its own provider's suggestions:

<div class="mb-pair" markdown>
![YouTube Music search with filters, suggestions and the top result](images/search-youtube-music.png)
![Beatport search with Tracks, Releases, Artists, Labels, Charts and Playlists filters](images/search-beatport.png)
</div>

YouTube offers YouTube Music's Songs, Videos, Albums, Artists, Featured and Community playlists; Beatport offers Tracks, Releases, Artists, Labels, Charts and Playlists. **Local library** searches song titles, artists, albums and artist names in your folders; while you type it suggests only matching recent searches, with no provider suggestions. Opening a result uses the page for its type, on the provider of its chip.

Search results stay above the on-screen keyboard while you type. Submit from the keyboard (or press **Back** to close it) and focus returns to the page; press **Down** through the results to the bottom Now Playing strip, then **OK** on the track to reopen the player.

## Library

![All sources on a TV with a test share and local music folder](images/library-all-sources.png)

Library opens on **All sources**. Select a service or music folder to narrow the shelves. Recent listening, liked songs and suggestions are separate. The folder shelves use the local index. Let the first scan finish if a new share looks empty. Use **Folders** to browse directories directly.

Backups carry the service and playback details for matching favorites and recent songs. Older likes and history entries may lack a source. They remain visible under **All sources** but do not appear under a service or folder filter.

### Moving to another TV

1. Open **Library → Master Backup**. Choose **Export backup** and select a writable destination with Android's document picker. The ZIP includes playlists, favorites, history, supported app settings, visualizer preferences, folder definitions, plugin references and provider order. Keep it private. It can reveal server names, usernames and listening history.
2. To carry SMB passwords, enable encryption, select each share to include and enter a passphrase of at least 12 characters before exporting. Keep the passphrase separately. Both formats use .mbk so TV pickers return the file instead of opening the ZIP. The encrypted filename includes “encrypted”. If Android restarts Milkbeat during file selection, the passphrase is lost and export stops. Enter it again and retry.
3. On the new TV select **Encrypted import or export** and enter the passphrase for an encrypted backup, then choose **Review backup**. Older master ZIP and app JSON files have fewer settings. Check the item counts and missing plugins before choosing **Restore**. Back up the destination first. Search history and settings can change.
4. Select a missing plugin to review its catalog installation. Milkbeat checks the plugin ID, signer and version before showing permissions. Only approve plugins you recognize. If a plugin is unavailable you can still import your data, but plugin state and playback order require compatible installations.
5. Existing folders with matching IDs stay intact. Grant local storage access again and supply credentials for other network protocols. Check each provider's sign-in status below the backup controls. Use its sign-in action to pair this TV. A restored plugin reference does not establish a working session.

The TV transfer supports up to 48 MiB for both the file and its expanded contents. It does not copy audio files, plugin binaries, MicroG accounts, session cookies or SSH keys.

### Provider libraries

![Library with a chip for each signed-in provider, then Folders, History, Watch later and Playlists](images/library-beatport.png)

Library starts with a chip for each signed-in provider that has a library. Picking one shows that account's own sections, such as its playlists, saved releases, followed artists and listening history. Provider lists load page by page; an unavailable provider does not hide the others, and a failed page can be retried.

![The Spotify chip in Library with Liked Songs and saved playlists](images/library-spotify.png)

The fixed sections follow the provider chips:

| Section | Contents |
| --- | --- |
| **Folders** | Your configured local and network sources, to browse folder by folder |
| **History** | Music and video activity recorded by the app |
| **Watch later** | Videos saved for later |
| **Playlists** | App playlists and playlists from every enabled, signed-in provider, including **Liked songs** |

Liked videos are not shown in this TV library. Private YouTube copies that earlier Milkbeat versions made of Spotify playlists stay in your YouTube account and appear under Playlists like any other YouTube playlist.

<div class="mb-pair" markdown>
![Library → Folders with an SMB source](images/library-folders.png)
![Browsing a folder with Back to folders, Refresh and Play folder](images/folder-browse.png)
</div>

## Albums, playlists and artists

Pages are laid out like YouTube Music on the web, with the same components for every provider.

- **Albums and playlists** keep the cover, details, **Play** and **Shuffle** on the left, with the tracks beside them. From Play or Shuffle, Right jumps to the first track.
- **Artists** open on their name, audience, description and portrait, with **Play**, **Shuffle**, **Mix** and **Subscribe**, followed by Top songs, Albums, Singles & EPs, Videos and more.

![A YouTube Music album page: cover and buttons on the left, numbered tracks on the right](images/album-page.png)

<div class="mb-pair" markdown>
![A YouTube Music artist page with portrait, buttons and Top songs](images/artist-page.png)
![The artist's Singles & EPs and Videos shelves](images/artist-page-shelves.png)
</div>
