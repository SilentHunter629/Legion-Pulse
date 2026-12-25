# Legion Pulse v16.2 — Home Legion PC & Googlebook Android Sync Notes

## Current Live Status (`v16.2` Web & Native Googlebook Android APK Published)
- `docs/index.html`, `android/` (pure Kotlin + Android WebView universal `x86_64` + `arm64-v8a` APK), `.github/workflows/build-android.yml`, `scripts/build-android.sh`, `CHANGELOG.md`, `README.md`, and `manifest.json` are live on `https://github.com/SilentHunter629/Legion-Pulse` and `https://silenthunter629.github.io/Legion-Pulse/`.
- Added in **v16.2**: **Native Googlebook & Android OS Support** — universal zero-`.so` APK (`Legion-Pulse-v16.2-Android-Googlebook.apk`), live `window.__LEGION_PULSE_ANDROID__` bridge wired into `desktop-bridge.js`, Android/ChromeOS detection in `detectLiveBrowserHardwareSnapshot()`, real Android telemetry (`BatteryManager`, `ActivityManager`, `StatFs`, `AudioManager`, `ConnectivityManager`, `PackageManager`), 18-Vector Android Security Sentinel auditing, and native Android Settings Panels.
- Windows `LegionPulse-Latest.exe` (`v16.01`) download link & SHA-256 remain intact in `manifest.json` so existing Windows auto-updaters stay verified until the next Windows C# rebuild.

## Syncing Your Home Legion Repo
When back at your home Legion PC:
1. Run `git pull origin main` in your source repository to pull the latest `docs/index.html`, `android/`, `scripts/build-android.sh`, `.github/workflows/build-android.yml`, `CHANGELOG.md`, `README.md`, and `manifest.json`.
2. When rebuilding the Windows C# `.exe`, update your local C# project's `AppVersion` constant to `16.2` and update `manifest.json` (`version`, `downloadUrl`, `sha256`) to match the newly compiled `.exe`.
3. Keep macOS native binary bundles aligned if rebuilding on macOS.
