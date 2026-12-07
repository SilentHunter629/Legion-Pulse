# Legion Pulse v13.01 — Home Legion PC Build Sync Notes

## Current Live Status (`v13.01` Published Directly from Work Laptop)
- All web & native Windows builds (`docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, `manifest.json`, `LegionPulse-Latest.exe`, and `Legion-Pulse-v13.01-Read-Only-Windows.zip`) are compiled and live on `https://github.com/SilentHunter629/Legion-Pulse` and `https://silenthunter629.github.io/Legion-Pulse/`.
- Fixed in **v13.01**: Smart OEM/Intel INF driver age thresholds + Windows Update catalog check via Deep Online OS Update Scan (`Microsoft.Update.Session`), live dual-GPU (`dGPU` + Intel/AMD `iGPU`) detection with virtual-adapter filtering, stale cached driver refresh on boot, and `os_updates` / `igpu_driver` Tab 2 action routing.

## Syncing Your Home Legion Repo
When back at your home Legion PC:
1. Run `git pull origin main` in your source repository to pull the latest `docs/index.html`, `CHANGELOG.md`, `README.md`, `LICENSE`, and `manifest.json`.
2. Update your local C# project's `AppVersion` constant to `13.01` and sync `ProbeInstantHardware` / `RunPowerShellSensorScanAsync` / `HandleSystemAction` for dual-GPU iGPU reporting, Windows Update catalog scan, and `igpu_driver` / `os_updates` actions.
3. Keep macOS native binary bundles aligned if rebuilding on macOS.
