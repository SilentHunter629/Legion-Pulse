# Legion Pulse v16.00 — Home Legion PC Build Sync Notes

## Current Live Status (`v16.00` Published Directly from Work Laptop)
- All web & native Windows builds (`docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, `manifest.json`, `LegionPulse-Latest.exe`, and `Legion-Pulse-v16.00-Read-Only-Windows.zip`) are compiled and live on `https://github.com/SilentHunter629/Legion-Pulse` and `https://silenthunter629.github.io/Legion-Pulse/`.
- Added in **v16.00**: **18-Vector Maximum-Ceiling Security AI** featuring **Executable YARA-Lite AI Predicates**, interactive **Teach AI: Trust / Flag Feedback**, **Non-Admin Real-Time WMI Process-Spawn Catcher**, **DPAPI-Encrypted HMAC-SHA256 3-Gen Triple-Vault + 1-Click Manifest Binary Self-Repair**, and **Vectors 15–18** (`Secure Boot/HVCI/LSA RunAsPPL`, `In-Memory C2 Named Pipes`, `HKCU COM & Startup .LNK Hijacks`, and `Event 7045/104/1102/4625 Forensics`).

## Syncing Your Home Legion Repo
When back at your home Legion PC:
1. Run `git pull origin main` in your source repository to pull the latest `docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, and `manifest.json`.
2. Update your local C# project's `AppVersion` constant to `16.00` (matching the 18-vector DPAPI backend).
3. Keep macOS native binary bundles aligned if rebuilding on macOS.
