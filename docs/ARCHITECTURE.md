# Architecture notes

## Process boundary

The Android app does not directly access Termux's private filesystem. `TermuxCommandBridge.java` calls Termux's documented `RUN_COMMAND` service and passes a shell script as a fixed argument. Termux must be installed, external commands must be enabled by the user, and the Android permission must be granted.

## Responsibilities

- `ui/`: Compose screens, theme, animated backdrop and reusable surfaces.
- `model/`: distro metadata.
- `core/DistroCommands.kt`: allow-listed Termux command generation.
- `core/TermuxCommandBridge.java`: Android-to-Termux service bridge.
- `core/NativeInfo.java` + `cpp/`: small JNI-based device diagnostic.
- `scripts/termux/`: independently runnable Termux installation helpers.

## Current scope

The current app is a working UI/controller scaffold with Termux command dispatch. It does not yet stream command stdout/stderr into the app, maintain an install database, download its own rootfs, or embed a standalone PRoot runtime. The Termux session is where command output and long-running installation output are shown.
