# Legion Pulse v13.02 — Home Legion PC Build Sync Notes

## Current Live Status (`v13.02` Published Directly from Work Laptop)
- All web & native Windows builds (`docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, `manifest.json`, `LegionPulse-Latest.exe`, and `Legion-Pulse-v13.02-Read-Only-Windows.zip`) are compiled and live on `https://github.com/SilentHunter629/Legion-Pulse` and `https://silenthunter629.github.io/Legion-Pulse/`.
- Improved in **v13.02**: Replaced cold sequential `powershell.exe` launch on standard scans with a parallel native C# sensor scanner (`RunFastNativeSensorScanAsync`), session static-hardware & XML/hotfix caching, targeted `Win32_PnPEntity` WQL filters, fast `wevtutil` WHEA checks, and 10s time-boxed Windows Update catalog verification.

## Syncing Your Home Legion Repo
When back at your home Legion PC:
1. Run `git pull origin main` in your source repository to pull the latest `docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, and `manifest.json`.
2. Update your local C# project's `AppVersion` constant to `13.02` and sync `RunFastNativeSensorScanAsync` / `ProbeInstantHardware` for parallel C# sensor polling.
3. Keep macOS native binary bundles aligned if rebuilding on macOS.
