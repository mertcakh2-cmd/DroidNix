#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
DISTRO="${1:-debian}"
case "$DISTRO" in debian|ubuntu|alpine|archlinux) ;; *) echo "Unsupported preset: $DISTRO" >&2; exit 2 ;; esac
proot-distro login "$DISTRO" -- /bin/sh -lc '
set -e
if command -v apt-get >/dev/null 2>&1; then
  export DEBIAN_FRONTEND=noninteractive
  apt-get update && apt-get upgrade -y
elif command -v apk >/dev/null 2>&1; then
  apk update && apk upgrade
elif command -v pacman >/dev/null 2>&1; then
  pacman -Syu --noconfirm
else
  echo "No supported package manager found" >&2
  exit 1
fi
'
