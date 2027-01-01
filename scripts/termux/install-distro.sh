#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
DISTRO="${1:-debian}"
case "$DISTRO" in
  debian) IMAGE="debian:stable" ;;
  ubuntu) IMAGE="ubuntu:24.04" ;;
  alpine) IMAGE="alpine:latest" ;;
  archlinux) IMAGE="archlinux/archlinux" ;;
  *) echo "Supported presets: debian, ubuntu, alpine, archlinux" >&2; exit 2 ;;
esac
if [ -z "${PREFIX:-}" ]; then echo "Run inside Termux." >&2; exit 1; fi
pkg install -y proot-distro
proot-distro install "$IMAGE" --name "$DISTRO"
echo "Installed $DISTRO. Start it with: proot-distro login $DISTRO"
