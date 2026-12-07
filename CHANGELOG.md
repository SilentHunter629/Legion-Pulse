# Legion Pulse — Official Version & Improvement Repository

**Current Version:** `v13.02` (2026-12-07)  
**Versioning Policy:** Major architectural/feature milestones increment X.00; Minor enhancements and fixes increment .XX and roll up under their parent Major Release.  
**License:** Free-to-Use Product (**Not Open-Source** • All Rights Reserved by **Silent Hunter**)  
**Credits:** Designed by **Silent Hunter** • Powered by **Google Antigravity**

---

## Release & Improvement History

### v13.00 — *Major Release* (2026-12-03)
- **v13.00 (Detected Computer Visual Showcase — Studio Match, Web Model Finder & Custom Photo Upload):** Added a hybrid Detected Computer Visual Showcase card across Tab 1 (visible in Essential, Normal & Advanced modes), Tab 8 Capabilities Studio, and Unified Full-Health Report headers — automatically matching and displaying a crisp studio hardware photo for the detected computer archetype (Slim Ultrabook / Aura Edition, Gaming Laptop, Unibody Pro Laptop, 2-in-1 Detachable, Mini Desktop, or Tempered-Glass Desktop Tower) completely offline, plus 1-click **Find Web Model Photo** (Wikimedia Commons search with local caching) and 1-click **Upload My PC Photo**.
- **v13.01 (Tab 2 Smart Intel/OEM Driver Verification, Dual-GPU iGPU Refresh & Real Online Update Scan — 2026-12-07):** Fixed false Intel driver warnings on Tab 2 caused by strict offline INF age cutoffs on OEM-validated drivers, wired **Deep Online OS Update Scan** to real Windows Update catalog verification (`Microsoft.Update.Session`), added dual-GPU (`dGPU` + Intel/AMD `iGPU`) live detection with virtual-adapter filtering, merged live WMI driver metadata on boot to prevent stale cached history from holding pre-update driver dates, fixed elevated scan piping, and wired up Tab 2 OS Update and Intel iGPU (`igpu_driver` -> Intel Driver & Support Assistant) action buttons.
- **v13.02 (Parallel Native C# Hardware Scanner & Fast Targeted WMI Probes — 2026-12-07):** Replaced the slow sequential cold `powershell.exe` launch on standard scans with a concurrent pure-C# hardware/sensor scanner (`RunFastNativeSensorScanAsync`) featuring session caching for static chassis/BIOS/hotfix/XML battery metadata, targeted `Win32_PnPEntity` class filtering, `PhysicalAdapter=TRUE` Wi-Fi queries, a ~34ms `wevtutil.exe` WHEA log query, direct Storage WMI/DriveInfo SSD checks, a 10-second time-boxed Windows Update catalog check, and scan-duration telemetry (`scanDurationMs`).

### v12.00 — *Major Release* (2026-12-03)
- **v12.00 (Audio & Speaker Quality Studio, Display Quality Scale, Touch Screen Detector & 3-Tier Info Modes):** Added dedicated Audio & Speaker Quality Engine across Tab 1 & Tab 8 (rating built-in speaker quality on a 5-tier *Basic -> Standard -> Good Tuned -> Premium Loud -> Studio Reference* visual scale, identifying exact speaker configuration & firing direction such as Upward/Side-Keyboard Quad Smart-Amp, 360° Rotating Soundbar, Angled Chamfered Stereo, Downward-Firing Bottom Stereo, or External/Monitor Output, listing supported audio formats including **Dolby Atmos**, **Nahimic 3D**, **DTS:X**, **SoundWire Smart-Amp** & **Bluetooth LE Audio**, plus 4 built-in 100% offline Web Audio Left/Right/Bass-Sweep/Stereo-Chime test buttons); added a 6-tier **Display Quality Scale** (`720p HD` -> `1080p FHD` -> `2K QHD` -> `2.8K / 3K+` -> `4K UHD` -> `5K+ Studio`) alongside explicit **Touch Screen: Enabled / Not Enabled** multi-touch detection; added a suite-wide 3-tier **Information Detail Level** selector (**Essential Only** strictly-the-basics view, **Normal** balanced view, and **Advanced** deep enthusiast SMBIOS/Display/DSP/Bus telemetry); and added automatic live GitHub Release update banner detection for Web & Instant-Open HTML builds.

### v11.00 — *Major Release* (2026-12-03)
- **v11.00 (Special Edition & PC Capabilities Hub + Whole-App Multi-Language Engine):** Added dedicated Tab 8 Special Capabilities Hub plus Header & Tab 1 Spotlight badges auto-detecting OEM Special Editions and built-in hardware capabilities for any computer — including **Lenovo Aura Edition** (`83HM` / `15ILL9` / `14ILL10` / `ThinkPad X1 Gen 13` / `ThinkPad X9` co-engineered with Intel: Aura Smart Modes [Shield, Attention, Collaboration, Wellness, Power], Tap-to-Share Smart Share [`F11`], VIP Smart Care, 47+ TOPS Copilot+ NPU, Lunar Lake On-Package LPDDR5X-8533 & PureSight Pro + Wi-Fi 7), Lenovo Legion AI Engine+ (`Fn+Q` / `Fn+R` / MUX / Conservation Mode), Microsoft Copilot+ AI PCs, Apple Silicon & Continuity, Microsoft Surface Studio/Pen, Framework Modular, ASUS ROG/ProArt, and Custom Desktop Rigs — complete with unit-specific keyboard shortcuts, Silent Hunter chat support, and filterable Section 8 in the Unified Full-Health Report; and overhauled the 32+ language engine into a reversible Whole-App DOM & Dynamic Phrase Translator that translates the entire application (all 8 tabs, header, slide-over menu, modals, dynamic diagnostic cards, Silent Hunter UI, and exported reports) and restores original English cleanly anytime.

### v10.00 — *Major Release* (2026-11-30)
- **v10.00 (Adaptive Gamers Hub, Hz/FPS Booster & Platform Compatibility Engine):** Added dedicated Tab 7 Gamers Hub tailored dynamically to the detected computer: interactive 60Hz -> 120Hz -> 240Hz display frame-latency explainer & 1-click refresh-rate booster, 6 live unit-specific hardware/OS game boosters (AC GPU wattage, Dual-Channel RAM & auto-start launcher diet, Game Mode/HAGS + DLSS/FSR/XeSS/MetalFX, NVMe DirectStorage shader headroom, and 5GHz/6GHz network jitter), filterable 9-platform Recommended Specs vs. Your Computer capability matrix (Steam, Xbox App / PC Game Pass, EA App & Epic Games, Battle.net/Riot/Ubisoft, Cloud Gaming, PSP PPSSPP & Handhelds, Classic Retro ROMs & PS1, PS2 PCSX2 & Dolphin, and PS3 RPCS3 & PCVR), genre graphics presets, Silent Hunter gaming chat support, and filterable Section 7 in the Unified Full-Health Report.

### v9.00 — *Major Release* (2026-11-30)
- **v9.00 (Unified Filterable Full-Health Report & Multi-Language Engine):** Replaced multiple cluttered report exports with one Unified, Section-Filterable Full-Health Report covering all 6 tabs (Subsystem Health, OS/Drivers/BIOS & System Dates 1-2-3, Wi-Fi/Startup/RAM/Standby, Tab 6 CPU/WebGL 3D/Thermal Stress Tests & Keyboard/Mouse Hz/Controller Drift Input Lab, Scan Delta & Improvements History, and DIY Parts & Tools, with interactive screen/PDF section toggles); and added automatic single-active-language detection (using ONLY the user's current active display language and ignoring secondary saved languages) plus a manual 32+ language selector with RTL support.

### v8.00 — *Major Release* (2026-11-30)
- **v8.00 (Guardrailed Unit Diagnostic, Part & Tool AI Advisor):** Added multi-mode Unit Diagnostic, Error, Part & Tool Advisor tailored strictly to computer hardware & Legion Pulse features, enforcing Verified Official OEM Sources first with a mandatory Warning + User Acknowledgment gate for Unofficial/Community routes, 1-click GitHub fix contributions, and 4 user-selectable modes: Offline Built-In Engine (0 MB bloat), Online Gemini 3.8 Interactions AI (0 MB local load), Optional Local AI Runtime (Ollama/NPU), and Simple Offline Mode (No AI).
- **v8.01–v8.02 (Minor Enhancements & Fixes):**
  - **Silent Hunter Phone-Bubble Chat Assistant:** Upgraded the Unit Advisor into 'Silent Hunter' — a viewport-following bottom-right phone-bubble chat assistant with a warm welcome greeting, minimizable & revisitable conversation history, formatted multi-line text composer, typo-tolerant plain-English & multi-turn follow-up understanding, and streamlined app-specific scope messaging.
  - **Tab 2 Hardware, Peripheral & Software Date Accuracy Overhaul:** Fixed Windows WMI/PnP UTC-to-local timezone shifts that pushed BIOS and GPU/peripheral INF driver dates back by 1 day, switched to exact DST-safe calendar-day age math, added non-admin battery XML capacity/part-ID lookup, excluded built-in IR/virtual cameras from Column 2 while separating live-connected vs. paired-offline Bluetooth devices with last-connected dates, and clarified OS build upgrades vs. initial PC setup dates across Columns 1–3.

### v7.00 — *Major Release* (2026-11-30)
- **v7.00 (Suite Customization & Efficiency Studio):** Slide-Over Menu & Theme/Background Studio (Cyber Dark, True OLED Black, Carbon Gunmetal, Clean Daylight + 5 Accent Swatches + Large Text Mode), 1-Click Copy Clean Spec Sheet, Startup Apps & Top RAM Hog Inspector, Overnight Modern Standby / Sleep Drain Checker, Split Router vs. Internet Latency & Wi-Fi Band Check, and Local Warranty Reminder Vault.
- **v7.01–v7.05 (Minor Enhancements & Fixes):**
  - **Clean Daylight Contrast Overhaul:** Rebuilt Clean Daylight mode across all tabs, modals, inputs, and tables with guaranteed WCAG contrast visibility for Green, Yellow, and Red status indicators across every background and accent preset.
  - **Zero-Tool Mac & Web Edition:** Added single-file offline Instant-Open .html + live 1-click GitHub Pages web app (opening on macOS with zero Apple Gatekeeper developer warnings), live Apple Silicon / ProMotion Hz browser auto-detection, and POSIX 0755 macOS .app ZIP permissions.
  - **Browser Sandbox Transparency:** Added a required Browser Edition Sensor Limitations pop-up & acknowledgment prompt (plus persistent Browser Limits header pill) so Web / Instant-Open HTML users clearly see which OS-sandboxed hardware metrics require the standalone desktop app.
  - **Auto OS Detection on Tab 3:** Added automatic Windows PowerShell vs. Apple Mac Terminal detection & switcher on Tab 3 (using built-in read-only macOS system_profiler/sysctl/ioreg -> pbcopy with zero developer tools or Gatekeeper prompts) plus a 1-click jump from the Browser Limitations modal.
  - **Report & Certificate Integrity:** Labeled OS-sandboxed web exports 'Browser Scan — Partial' with 'Requires Standalone App' badges instead of placeholder Verified Healthy metrics, eliminated duplicate/nested model strings in headers, added Proprietary Free-to-Use license notices, and trimmed Improvements Report PDF printouts by making the app changelog collapsible and hidden in print by default.

### v6.00 — *Major Release* (2026-11-30)
- **v6.00 (Universal PC, Laptop & Apple Mac Engine):** Real-time pre-launch Splash Verification Gate (verifying exact device model, chassis form factor & hydrating all 6 tabs before opening main window), full Desktop Tower / Mini PC / All-in-One / Laptop / 2-in-1 / MacBook / Mac Desktop (iMac, Mac mini, Mac Studio, Mac Pro) adaptation, AC Mains PSU vs. Battery intelligence, and native macOS .app bundles (Apple Silicon & Intel).
- **v6.01–v6.02 (Minor Enhancements & Fixes):**
  - **Branded Exports & 1-Click GitHub Sync:** Embedded Spartan Legion Pulse logo and Silent Hunter / Google Antigravity credits into all printable HTML & JSON exports, and simplified 1-click GitHub download & automatic Release/Branch update sync.
  - **Dynamic Stress & Input Lab Adaptation:** Added dynamic Tab 6 CPU, thread count, WebGL GPU, fullscreen display resolution, and input lab adaptation across all devices, eliminating hardcoded Core Ultra 9 copy.

### v5.00 — *Major Release* (2026-11-29 – 2026-11-30)
- **v5.00 (Complete Pro Diagnostic & Safety Suite):** dGPU battery wake-lock detector, Wi-Fi 6E/7 link & latency check, SSD free-space & NVMe speed benchmark, 1-click HTML Health Certificate, Pre-Update Restore Point & Driver Snapshot, Wear Trend Forecaster charts, Automated Stress Thermal Curve, Interactive Keyboard/Mouse Hz/Gamepad Drift Lab, Authenticode check, and Simple/Detailed view toggle.
- **v5.01–v5.03 (Minor Enhancements & Fixes):**
  - **Instant C# Probe & Self-Updater:** Fixed Surface Pro & multi-device hardware detection via pure-C# instant probe + time-boxed Windows Update check, and added automatic self-install updates across Cloud Sync folders, Manifest URLs & GitHub Releases.
  - **Improvements & Downloads Vault:** Added Since-Day-1 Improvements & Downloads Repository Vault (auto-tracking OS updates, GPU drivers, BIOS upgrades, display Hz boosts, safety snapshots, health score gains & app version history) plus release-repository changelog feed.
  - **Cross-Brand Copy & Profile Purity:** Eliminated all remaining Legion-specific strings (83KY, RTX 5070, 84Wh, PureSight, Fn+R, Slim-Tip) on non-Legion PCs across Tabs 1–6, DIY guides, Fault Simulator, and Surface Pro profiles.

### v4.00 — *Major Release* (2026-11-29)
- **v4.00 (Multi-Brand Laptop & Update Readiness Engine):** Universal multi-brand laptop auto-adaptation (Lenovo, HP, Dell, ASUS, MSI, Acer, Razer, MacBook, Framework), Linux & macOS standalone builds, and full OS Update, GPU Driver & BIOS Readiness Suite.
- **v4.01–v4.04 (Minor Enhancements & Fixes):**
  - **Spartan Brand Identity & Boot Splash:** Integrated custom Spartan Legion Pulse app icon (.ico & header) and 4.5s pre-launch credit splash screen (Designed by Silent Hunter • Powered by Google Antigravity).
  - **Unified Version Pipeline:** Unified Major (X.00) & Minor (.XX) version tracking across EXE metadata, splash screen, header badge, exports, and in-app changelog.
  - **Hardware Lifecycle & EDID Dates:** Added product manufacture, EDID display, external peripheral, and OS/BIOS/driver install dates, plus clean loaded window title (Legion Pulse vX.XX) with descriptive executable naming.
  - **Splash Polish & Share Exporter:** Refined splash screen spacing and logo transparency alongside an Email Share & Read-Only package exporter.

### v3.00 — *Major Release* (2026-11-29)
- **v3.00 (Standalone Offline-First Native Engine):** Compiled standalone 100% offline-first Windows EXE with embedded Tailwind/fonts, 1-click direct WMI/SMART/NVIDIA-SMI hardware scanning, local disk storage, and opportunistic online auto-updater & debug sync.
- **v3.01 (Minor Enhancements & Fixes):** **Live Display Refresh-Rate Switcher** — Added Win32 hardware display refresh-rate live listener (WM_DISPLAYCHANGE) and 1-click 60Hz / 100Hz / 120Hz / 240Hz display switcher.

### v2.00 — *Baseline Release* (2026-11-29)
- **v2.10:** Original Google Gemini HTML diagnostic prototype for Lenovo Legion 7i Gen 10.

### v1.00 — *Project Conception* (2026-11-28)
- **v1.00 (Conception):** Created the initial concept and working V1 prototype of a plain-English hardware diagnostic tool tailored to the Lenovo Legion 7i Gen 10 (16IAX10), built to verify internal hardware health without manufacturer bloatware or heavy tech jargon.
