# Legion Pulse v14.00 — Home Legion PC Build Sync Notes

## Current Live Status (`v14.00` Published Directly from Work Laptop)
- All web & native Windows builds (`docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, `manifest.json`, `LegionPulse-Latest.exe`, and `Legion-Pulse-v14.00-Read-Only-Windows.zip`) are compiled and live on `https://github.com/SilentHunter629/Legion-Pulse` and `https://silenthunter629.github.io/Legion-Pulse/`.
- Added in **v14.00**: **Tab 9 (`9. Security AI`) Autonomous AI Anti-Virus, Trojan & Remote-Monitoring Sentinel** (100% Read-Only Advisory Mode — 8-vector parallel native C# security audit, Authenticode + Abuse.ch Feodo C2 socket inspector, RMM/remote-monitoring detector, live Webcam/Mic active stream spyware detector, Defender stealth-exclusion detector, self-learning baseline & autonomous behavioral rule synthesizer, Silent Hunter security chat, and Unified Full-Health Report Section 9).

## Syncing Your Home Legion Repo
When back at your home Legion PC:
1. Run `git pull origin main` in your source repository to pull the latest `docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, and `manifest.json`.
2. Update your local C# project's `AppVersion` constant to `14.00` and sync `RunSecurityAuditScanAsync` + `saveSecurityBrain` + `securityBrain` bootstrap hydration.
3. Keep macOS native binary bundles aligned if rebuilding on macOS.
