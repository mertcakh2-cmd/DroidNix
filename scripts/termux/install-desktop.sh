#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
DISTRO="${1:-debian}"
case "$DISTRO" in debian|ubuntu|alpine|archlinux) ;; *) echo "Unsupported preset: $DISTRO" >&2; exit 2 ;; esac
proot-distro login "$DISTRO" -- /bin/sh -lc '
set -e
if command -v apt-get >/dev/null 2>&1; then
  export DEBIAN_FRONTEND=noninteractive
  apt-get update
  apt-get install -y xfce4 dbus-x11
elif command -v apk >/dev/null 2>&1; then
  apk update
  apk add xfce4 dbus
elif command -v pacman >/dev/null 2>&1; then
  pacman -Sy --noconfirm xfce4 dbus
else
  echo "No supported package manager found" >&2
  exit 1
fi
'
echo "XFCE packages installed. Install the Termux:X11 Android app and companion package before launching the desktop."
