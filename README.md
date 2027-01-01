<div align="center">
  <img src="assets/icons/droidnix-penguin.svg" width="132" alt="DroidNix penguin logo" />
  <h1>DroidNix</h1>
  <p><b>Your Android device. A Linux workspace.</b></p>
  <p>Kotlin · Java · C++ · Bash · Jetpack Compose · Termux · PRoot-Distro</p>
  <p>
    <img alt="Android" src="https://img.shields.io/badge/Android-26%2B-3DDC84?style=flat-square&logo=android&logoColor=white" />
    <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white" />
    <img alt="C++" src="https://img.shields.io/badge/C%2B%2B-17-00599C?style=flat-square&logo=cplusplus&logoColor=white" />
    <img alt="License" src="https://img.shields.io/badge/License-MIT-8B7CFF?style=flat-square" />
  </p>
</div>

---

## ✦ About

DroidNix is an independent Android frontend for building and managing Linux userlands through **Termux + PRoot-Distro**. It is inspired by the idea of bringing desktop Linux workflows to Android, but it has its own name, UI, code and assets. It is not affiliated with Andronix, Termux, or any Linux distribution.

### What is included

- Dark, animated Compose dashboard with gradient lighting, glass-style panels and responsive navigation.
- Distribution picker presets for Debian, Ubuntu, Alpine and Arch Linux.
- Termux integration using the documented `com.termux.RUN_COMMAND` service.
- Bash scripts for bootstrap, install, start, update, desktop setup, X11 setup, diagnostics and removal.
- Java bridge for Termux intents.
- C++17 JNI diagnostics library for native architecture reporting.
- Desktop setup helpers for XFCE with Termux:X11.
- GitHub Actions Android build workflow and a Termux `gh` publishing script.

## ⚠️ Runtime architecture

DroidNix does **not** bundle a PRoot binary or Linux root filesystem. The actual userland engine is supplied by Termux's `proot-distro` package. The Android app is the UI/controller layer and asks Termux to run fixed, allow-listed commands. This avoids shipping unverified native executables or pretending that a screen animation is a real Linux installation.

PRoot-Distro runs a Linux userland without Android root, but it is not a full virtual machine and does not provide a separate Linux kernel. Some Linux programs that require kernel namespaces, systemd, privileged mounts or hardware access will not work.

## 🧱 Stack

| Layer | Technology | Role |
|---|---|---|
| App UI | Kotlin + Jetpack Compose | Screens, navigation, animation and state |
| Android bridge | Java | Calls Termux `RUN_COMMAND` service |
| Native diagnostics | C++17 + JNI | Reads native machine architecture |
| Runtime scripts | Bash | Installs and controls PRoot-Distro |
| Linux rootfs | Termux PRoot-Distro | Debian / Ubuntu / Alpine / Arch environments |
| Desktop | XFCE + Termux:X11 | Optional graphical Linux session |

## 📱 Requirements

- Android 8.0 (API 26) or newer.
- Termux from the official F-Droid or GitHub distribution.
- Android Studio with JDK 17, Android SDK 37, NDK 28.2 and CMake 3.22.1 to build the app.
- For graphical desktop: the Termux:X11 Android app and its Termux companion package.
- Several GB of free space is recommended for a desktop root filesystem. Actual space depends on distribution and selected packages.

## 🔐 Connect DroidNix to Termux

1. Install and open Termux once.
2. In Termux, create or edit `~/.termux/termux.properties` and add:

   ```properties
   allow-external-apps=true
   ```

3. Restart Termux so the setting is applied.
4. Open Android Settings → Apps → DroidNix → Permissions → Additional permissions.
5. Grant **Run commands in Termux environment**.
6. Open DroidNix → Settings → Prepare Termux runtime.

The Termux `RUN_COMMAND` API requires both the Android permission and the `allow-external-apps` property. Treat this as a privileged integration: only install DroidNix builds you trust.

## 🐧 Install your first distro

From Termux directly:

```bash
pkg update -y
pkg install -y proot-distro
proot-distro install debian:stable --name debian
proot-distro login debian
```

Or use the DroidNix distribution screen after enabling the Termux connection. Available presets:

```text
debian
ubuntu
alpine
archlinux
```

Check the current PRoot-Distro image list before relying on a specific tag or alias; available images can change upstream.

## 🖥️ Optional XFCE desktop

Run the included X11 package helper, install the matching Termux:X11 Android app from its official project releases, then install XFCE in the chosen rootfs:

```bash
bash scripts/termux/setup-x11.sh
bash scripts/termux/install-desktop.sh debian
bash scripts/termux/start-desktop.sh debian
```

The desktop launcher uses `DISPLAY=:0` and the Termux:X11 shared socket. Desktop startup can vary by distro and device; it is a best-effort helper, not a guarantee that every desktop package set works identically.

## 🛠️ Build in Android Studio

1. Open the repository folder in Android Studio.
2. Install Android SDK Platform 37, NDK 28.2.13676358 and CMake 3.22.1 when prompted.
3. Use JDK 17 for Gradle.
4. Sync and run the `app` configuration.

The root project uses AGP 9.5.0 with its built-in Kotlin support, Kotlin Compose compiler plugin 2.5.0 and Compose BOM 2026.12.00.

## 🧪 Shell script checks

```bash
bash scripts/check-shell.sh
```

These checks validate Bash syntax only; they do not install Linux distributions or test Termux on a device.

## 🚀 Publish from Termux with `gh` + `git`

Download `DroidNix-GitHub-Ready.zip` to Android's Download folder, then extract and publish from Termux with this complete sequence:

```bash
termux-setup-storage
pkg update -y && pkg install -y unzip git gh
mkdir -p ~/projects && cd ~/projects
unzip -o ~/storage/downloads/DroidNix-GitHub-Ready.zip
cd DroidNix
gh auth login
bash scripts/publish-termux.sh DroidNix public
```

For a private repository, use `private` instead of `public` in the final command. The archive must be in `~/storage/downloads`; adjust the ZIP path if you saved it elsewhere.

The shorter command, when you are already inside the extracted project folder, is:

```bash
bash scripts/publish-termux.sh DroidNix public
```

The script also accepts `bash scripts/publish-termux.sh DroidNix private` when you prefer a private repository.

The script installs `git` and `gh`, reads the authenticated GitHub owner with `gh api user`, sets a GitHub no-reply commit identity, creates the repository under that account (or pushes to the matching existing repository), then pushes `main`. Authenticate once first with:

```bash
gh auth login
```

No personal access token is embedded in this repository.

## 📂 Project map

```text
DroidNix/
├── app/src/main/java/com/deos/droidnix/
│   ├── MainActivity.kt
│   ├── core/
│   │   ├── DistroCommands.kt
│   │   ├── NativeInfo.java
│   │   └── TermuxCommandBridge.java
│   ├── model/LinuxDistro.kt
│   └── ui/
│       ├── DroidNixApp.kt
│       ├── components/GlassCard.kt
│       ├── decoration/Backdrop.kt
│       └── theme/{Color,Theme}.kt
├── app/src/main/cpp/{CMakeLists.txt,native-lib.cpp}
├── scripts/termux/*.sh  # bootstrap, install, update, desktop, X11, doctor, remove
├── scripts/publish-termux.sh
├── scripts/fetch-linux-icon.sh
└── assets/icons/
```

## 📜 License

The project source code is licensed under the MIT License. Third-party runtime components keep their own licenses; see their upstream repositories before redistributing binaries. The penguin logo in `assets/icons/droidnix-penguin.svg` is an original DroidNix asset. The official Tux source and attribution notes are recorded in `assets/icons/ICON_SOURCE.md`.
