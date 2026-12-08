# AOT Vita — Wings of Freedom Edition

This branch turns the Android launcher into a focused Vita3K front end for **A.O.T. Wings of Freedom / Attack on Titan (PS Vita)**.

## Scope

- Uses the existing Vita3K native emulator and SDL rendering activity. It does not replace or simulate the emulator.
- Shows only recognized A.O.T. Wings of Freedom regional packages on the main dashboard. Other installed Vita titles are not deleted.
- Reuses the existing firmware, PKG, ZIP and VPK installation flows.
- Launches the installed AOT package through the existing Vita3K launch intent and native session path.
- Opens per-title graphics settings and the existing touch-layout editor using the installed region's Title ID, so AOT changes do not overwrite global settings.
- Uses a distinct Android application ID (`org.vita3k.emulator.aot`) and app label (`AOT Vita`) so the release can be installed beside a normal Vita3K build.

## Recognized Vita Title IDs

| Region | Title ID |
| --- | --- |
| Europe / Australia | `PCSB00898` |
| North America | `PCSE00812` |
| Japan | `PCSG00762` |
| Asia | `PCSH00253` |
| Korea | `PCSH00257` |

Title ID matching is normalized to uppercase alphanumeric characters. The dashboard picks the most recently played supported regional copy if more than one is installed.

The Vita3K compatibility page currently lists `PCSB00898` as **Playable**. That label is specific to the listed build/report and is not a guarantee that every region, device, driver, or game update will behave identically. Test the exact package on the target device.

## Import and legal notes

The app does not include PS Vita firmware, game data, updates, DLC, or license files. Import files dumped from a console or otherwise obtained lawfully by the user. The application keeps the existing Vita3K installation and license validation behavior.

## Build identity

- Android namespace: `org.vita3k.emulator` (unchanged for the existing source packages)
- Android application ID: `org.vita3k.emulator.aot`
- Version: `0.2.1-aot1` / version code `22`
- ABI filters: `arm64-v8a`, `x86_64` (unchanged)
- Minimum Android: API 28 (unchanged)

The new package ID gives this edition a separate app-data directory. Firmware and game content imported into a normal Vita3K installation are therefore not automatically shared with AOT Vita; import them into AOT Vita through its existing setup and install screens.
