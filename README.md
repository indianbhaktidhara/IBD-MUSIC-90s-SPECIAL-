# IBD Music — Indian Bhakti Dhara Player

A responsive music player pre-loaded with **38 unique audio tracks** from the IBD Google Drive `Music` folder (`1A3aSQwX5bd0LucZs-j1RxQPt-gb0fVrT`), complete with a **Web Audio API Studio Audio Enhancer** (Dolby Spatial, DTS Surround, Bass Boost, Bhajan Hall, Vocal/Aarti, Night/Loudness, 5-Band EQ, 3D Reverb, Dynamics Leveler, and Live Frequency Visualizer).

## Files Included
- `index.html` — Complete standalone web player (no build step required)
- `cover.png` — Album cover artwork
- `tracks.json` — Clean deduplicated JSON catalog of all 38 Drive tracks
- `AudioEnhancer.kt` — Native Android `audiofx` enhancer for your Kotlin/APK app

## Deploy on GitHub Pages (Free)
1. Create a new public repository on GitHub (e.g. `ibd-music`).
2. Upload `index.html`, `cover.png`, `tracks.json`, `AudioEnhancer.kt`, and `README.md`.
3. Open **Settings → Pages**.
4. Under **Source**, choose **Deploy from a branch**, select `main` and `/ (root)`, then click **Save**.
5. Your live player will be published at `https://<your-username>.github.io/ibd-music/`.

## Use in Google AI Studio
1. Open [aistudio.google.com](https://aistudio.google.com) → **Build** (or a new chat).
2. Upload `index.html` and `tracks.json` (or paste their contents).
3. Prompt example: *"Use this `index.html` and `tracks.json` as the base for my IBD Music web app. Keep all 38 tracks and the Audio Enhancer intact, and add [your next feature]."*

## Audio Enhancer Notes
- **Web Player (`index.html`)**: Presets, 5-Band EQ, Bass Boost, 3D Surround/Reverb, and Compressor run live via Web Audio API when you load a local MP3/M4A file (**Load Local MP3 for Live DSP**). Embedded Google Drive previews handle their own audio internally.
- **Android APK (`AudioEnhancer.kt`)**: Attach `AudioEnhancer(exoPlayer.audioSessionId)` (or `mediaPlayer.audioSessionId`) to enhance **all** streamed and local tracks natively on Android.
