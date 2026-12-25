<p align="center">
  <img src="assets/icon.png" width="160" height="160" alt="Apple Music TV Icon" />
</p>

<h1 align="center">Apple Music TV</h1>

<p align="center">
  Native Apple Music client for Fire TV, Android TV, and Google TV with SF Pro typography, persistent background playback, and compact TV caching.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android%20TV%20%7C%20Fire%20TV%20%7C%20Google%20TV-black?logo=android" alt="Android TV | Fire TV | Google TV" />
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL--3.0-green" alt="GPL-3.0 License" /></a>
</p>

> Bring your own Apple Music subscription. Streams are decrypted locally for personal playback only. Not affiliated with Apple. No analytics, no tracking, no backend of our own — see **[Privacy](PRIVACY.md)** for every service the app talks to and why.

---

## What it does

- **Listen Now, Browse, Library, Search** — Apple's real editorial shelves, laid out for a remote.
- **Now Playing** with a live, beat-reactive album-colour background, **motion album art**, and **word-by-word synced lyrics** — plus **translation** and **pronunciation** (romaji / pinyin, downloadable kanji pack) in your language.
- **Apple Music Sing** — attenuate the lead vocal so you can sing along, with an adjustable amount (and an optional "only while a line is sung" mode).
- **AutoMix** — beat-matched, tempo-locked crossfades between tracks, like a DJ set.
- **Radio tab** — Apple Music radio shelves plus a keyless internet-radio directory, with **Shazam** song ID for whatever's playing.
- **Artist pages, playlists, albums, music videos, and uploaded/iTunes-Match songs** — full catalog navigation and playback.
- **Guest queue** — friends scan a QR with their phone to add or reorder songs, with TV-side permission levels.
- **Game controller support** — map tabs, transport, and menu to a gamepad, with optional **rumble to the bass**. Also works on **phones / tablets** (touch).
- **Runs standalone on the TV** — pure-Kotlin Widevine/CENC pipeline decrypts streams on-device (optional PC proxy server also supported with mDNS rediscovery).
- **SF Pro typography (fork):** Bundles SF Pro Text and SF Pro Display Bold across the Compose TV theme instead of the default system font.
- **Background audio (fork):** Keeps music playing when leaving the app rather than pausing in `onStop()` (unless Low Power quit-on-exit is enabled).
- **Tuned for TV memory (fork):** Reduces Coil image caches to 24 MB in memory and 64 MB on disk, and adds R8/ProGuard minification and resource shrinking for release APKs.

## Install

Requires Android SDK / JDK 17 and `adb`:

```zsh
git clone https://github.com/passs0/apple-music-tv.git
cd Apple-Music-TV/android
./gradlew assembleRelease
adb connect <TV_IP>
adb install -r app/build/outputs/apk/release/app-release.apk
```

Open `http://<TV_IP>:8080` on your phone or browser (or scan the on-screen QR code) to enter your `Music-User-Token` (see [docs/TECHNICAL.md](docs/TECHNICAL.md#getting-your-music-user-token)).

## Development

Built with Jetpack Compose for TV, Media3 (ExoPlayer), Hilt, Retrofit/Moshi and Coil. Architecture, the on-device Widevine/CENC pipeline, the auth flow, CI, and build notes live in **[docs/TECHNICAL.md](docs/TECHNICAL.md)**.

See [CONTRIBUTING.md](CONTRIBUTING.md) to build it, [PRIVACY.md](PRIVACY.md) for exactly which services the app calls and why, [SECURITY.md](SECURITY.md) for token handling, and [ROADMAP.md](ROADMAP.md) for what's planned.

## Credits

- Forked from [JObersi10/apple-music-tv](https://github.com/JObersi10/apple-music-tv).
- Decryption workflow adapted from [gamdl](https://github.com/glomatico/gamdl) (MIT) and [pywidevine](https://github.com/devine-dl/pywidevine) (GPL-3.0).
- **Lyrics** are provided by [Spicy Lyrics](https://spicylyrics.org) via its API; the **"Lyrics Renderer v2"** Canvas renderer is adapted from [spicy-player](https://github.com/TheX24/spicy-player) (AGPL-3.0). Full attribution is in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
- Built with [Google Antigravity](https://antigravity.google) — SF Pro theme integration, background playback, cache tuning, and release build configuration, steered and tested by hand.

## License

[GPL-3.0](LICENSE) — Apple Music, its content, and its trademarks belong to Apple. For personal use only; not affiliated with Apple.
