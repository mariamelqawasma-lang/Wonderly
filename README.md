# Wonderly 1.0 (Android)

Wonderly is an offline-first study companion with a calm, customizable interface.

## Included in this first version
- Arabic (default) and English interface.
- Six color themes: pink, soft green, soft blue, lavender, cream, and peach.
- Adjustable interface/text scale (85%–130%).
- Study Academy: add subjects and study tasks, mark tasks complete, and keep data locally.
- Library: import PDF files into on-device IndexedDB storage and reopen/delete them offline.
- Focus Room: 15/25/40/50-minute focus timer.
- Optional wallpaper chosen from the device.
- New Wonderly launcher icon and app label.

## Important scope notes
- This build does not yet include Haikyuu!! or other anime-specific visual packs, music playback, whiteboard, games, or a 3D room. Those were planned as later phases.
- No AI-generated anime images are included. The app starts with a clean paper-inspired interface; add only artwork you have permission to use.
- The focus timer runs while the app is open; Android may pause it if the app is closed or the device restricts background activity.
- PDF storage uses the WebView's local IndexedDB. Clearing app storage or uninstalling the app can erase locally saved data.
- Android notifications are not part of this first version.

## Build the APK with GitHub Actions
1. Extract this ZIP on your phone or computer.
2. Upload the **contents** of the `Wonderly-Android` folder to a GitHub repository (the project root must contain `settings.gradle.kts`, `build.gradle.kts`, and the `app` folder).
3. Open the repository's **Actions** tab.
4. Select **Build Wonderly APK** and press **Run workflow** (or push a commit; the workflow also runs on pushes).
5. Wait for the run to finish successfully.
6. Open the completed run, scroll to **Artifacts**, and download `Wonderly-1.0-debug-apk`.
7. Extract the artifact ZIP and install `app-debug.apk` on your Android phone. Allow installation from the browser/file manager if Android asks.

## Installing alongside Rosie Journal
Wonderly uses a new application ID (`com.wonderly.app`), so it installs as a separate app and does not overwrite Rosie Journal or its local data.

This is a debug build workflow, not a Play Store release.
