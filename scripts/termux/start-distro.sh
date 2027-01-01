#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
DISTRO="${1:-debian}"
exec proot-distro login "$DISTRO"
