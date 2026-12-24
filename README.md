<p align="center">
  <img src="assets/icon.png" width="160" height="160" alt="Apple Music TV Icon" />
</p>

<h1 align="center">Apple Music TV</h1>

<p align="center">
  Native Apple Music client for Fire TV, Android TV, and Google TV with SF Pro typography, persistent background playback, and compact TV caching.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android%20TV%20%7C%20Fire%20TV-black?logo=android" alt="Android TV | Fire TV" />
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL--3.0-green" alt="GPL-3.0 License" /></a>
</p>

---

## What it does

- **Catalog & playback:** Listen Now, Browse, Library, Search, artist/album/playlist pages, music videos, radio stations, and word-synced lyrics built with Jetpack Compose for TV and Media3.
- **On-device decryption:** Pure-Kotlin Widevine/CENC pipeline decrypts streams locally for personal playback using your own Apple Music subscription and Music-User-Token (optional PC proxy also supported).
- **SF Pro typography (fork):** Bundles SF Pro Text and SF Pro Display Bold across the Compose TV theme instead of the default system font.
- **Background audio (fork):** Keeps music playing when leaving the app rather than pausing in `onStop()`.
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

Open `http://<TV_IP>:8080` on your phone or browser to enter your `Music-User-Token` (see [docs/TECHNICAL.md](docs/TECHNICAL.md#getting-your-music-user-token)).

## Credits

- Forked from [JObersi10/apple-music-tv](https://github.com/JObersi10/apple-music-tv).
- Decryption workflow adapted from [gamdl](https://github.com/glomatico/gamdl) and [pywidevine](https://github.com/devine-dl/pywidevine). See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
- Built with [Google Antigravity](https://antigravity.google) — SF Pro theme integration, background playback, cache tuning, and release build configuration, steered and tested by hand.

## License

[GPL-3.0](LICENSE) — Apple Music, its content, and its trademarks belong to Apple. For personal use only; not affiliated with Apple.
