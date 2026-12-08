# Legion Pulse v15.01 — Home Legion PC Build Sync Notes

## Current Live Status (`v15.01` Published Directly from Work Laptop)
- All web & native Windows builds (`docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, `manifest.json`, `LegionPulse-Latest.exe`, and `Legion-Pulse-v15.01-Read-Only-Windows.zip`) are compiled and live on `https://github.com/SilentHunter629/Legion-Pulse` and `https://silenthunter629.github.io/Legion-Pulse/`.
- Added in **v15.01**: **Tab 9 AI Learned Report** integrated into Tab 9 (`#aiLearnedReportSection`), Unified Full-Health Report Section 9, and Silent Hunter AI Chat — showing everything Sentinel currently understands about the host alongside a sealed chronological journal of learned baselines, implemented rules, threat-feed patch upgrades, and patrol-to-patrol changes. Revamped Mission & Side-by-Side Microsoft Defender security documentation, `LICENSE` (`v15.01`, All 9 Tabs), and Windows/macOS `v15.01` bundle metadata are all synchronized.

## Syncing Your Home Legion Repo
When back at your home Legion PC:
1. Run `git pull origin main` in your source repository to pull the latest `docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, and `manifest.json`.
2. Update your local C# project's `AppVersion` constant to `15.01` (matching `v15.00` 14-vector backend).
3. Keep macOS native binary bundles aligned if rebuilding on macOS.
