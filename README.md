<p align="center">
  <img src="assets/icon.png" width="160" height="160" alt="Apple Music TV Icon" />
</p>

<h1 align="center">Apple Music TV</h1>

<p align="center">
  Native Apple Music client for Fire TV, Android TV, and Google TV with on-device playback, synced lyrics, SF Pro typography, and background audio.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android%20TV%20%7C%20Fire%20TV%20%7C%20Google%20TV-black?logo=android" alt="Android TV | Fire TV | Google TV" />
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL--3.0-green" alt="GPL-3.0 License" /></a>
</p>

> Bring your own Apple Music subscription. Streams are decrypted locally for personal playback only. Not affiliated with Apple. No analytics or tracking — see [Privacy](PRIVACY.md) for every service the app contacts and why.

---

## What it does

- **Home, New, Videos, Radio, Library, Search, and Now Playing:** Full Apple Music navigation, editorial shelves, music videos, and uploaded or matched songs laid out for a TV remote, with touch support on phones and tablets.
- **Now Playing and synced lyrics:** Beat-reactive album-color backgrounds, motion album art, and word-by-word synced lyrics with optional translation and pronunciation (romaji and pinyin, plus a downloadable Japanese dictionary).
- **Apple Music Sing and AutoMix:** Adjustable lead-vocal attenuation for singing along, and beat-matched, tempo-locked crossfades between tracks.
- **Radio and Shazam song ID:** Apple Music radio shelves plus a keyless internet-radio directory with built-in song identification.
- **Guest queue and game controllers:** Friends can scan a QR code to add or reorder songs with TV-side permission controls, and you can map tabs, playback, and bass-reactive rumble to a gamepad.
- **Standalone TV playback:** Decrypts and plays streams directly on-device, with optional PC proxy server support and automatic local network discovery.
- **SF Pro typography (fork):** Uses SF Pro across the TV interface instead of the default system font.
- **Background audio (fork):** Keeps music playing when leaving the app (unless Low Power quit-on-exit is enabled).
- **Tuned for TV memory (fork):** Caps artwork caches to 24 MB in memory and 64 MB on disk, and shrinks release builds for smaller APKs.

## Install

Requires Android SDK (compileSdk 35), JDK 17, and `adb`:

```zsh
git clone https://github.com/passs0/apple-music-tv.git
cd apple-music-tv/android
./gradlew assembleRelease
adb connect <TV_IP>
adb install -r app/build/outputs/apk/release/app-release.apk
```

On first launch, open `http://<TV_IP>:8080` on your phone or browser (or scan the on-screen QR code) to either paste your `Music-User-Token` or type your Apple ID on your phone to relay sign-in into the TV's in-app login (you can also sign in directly on the TV, or see [docs/TECHNICAL.md](docs/TECHNICAL.md#getting-your-music-user-token)).

For architecture details, contributing guidelines, security notes, and planned work, see [docs/TECHNICAL.md](docs/TECHNICAL.md), [CONTRIBUTING.md](CONTRIBUTING.md), [SECURITY.md](SECURITY.md), and [ROADMAP.md](ROADMAP.md).

## Credits

- Upstream project: [JObersi10/apple-music-tv](https://github.com/JObersi10/apple-music-tv).
- Decryption workflow adapted from [gamdl](https://github.com/glomatico/gamdl) (MIT) and [pywidevine](https://github.com/devine-dl/pywidevine) (GPL-3.0).
- Lyrics provided by [Spicy Lyrics](https://spicylyrics.org), with the Lyrics Renderer v2 engine adapted from [spicy-player](https://github.com/TheX24/spicy-player) (see [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)).
- Built with [Google Antigravity](https://antigravity.google) — SF Pro typography, persistent background audio, TV memory tuning, and release build configuration on top of upstream apple-music-tv, steered and tested by hand.

## License

[GPL-3.0](LICENSE) — Apple Music, its content, and its trademarks belong to Apple. For personal use only; not affiliated with Apple.
