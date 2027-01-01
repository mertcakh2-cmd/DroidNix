#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
DISTRO="${1:-debian}"
command -v proot-distro >/dev/null 2>&1 || { echo "Install proot-distro first." >&2; exit 1; }
command -v termux-x11 >/dev/null 2>&1 || echo "Warning: termux-x11 command not found; install the Termux:X11 companion package."
am start --user 0 -n com.termux.x11/com.termux.x11.MainActivity >/dev/null 2>&1 || true
exec proot-distro login "$DISTRO" --shared-tmp --shared-x11 -- /bin/sh -lc 'export DISPLAY=:0; startxfce4'
