#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
if [ -z "${PREFIX:-}" ]; then
  echo "Run this script inside Termux." >&2
  exit 1
fi
pkg update -y
pkg install -y x11-repo
pkg install -y termux-x11-nightly
cat <<'EOF'
Termux:X11 companion package installed.
Install the matching Termux:X11 Android app from its official project page,
open it once, then use scripts/termux/start-desktop.sh <distro>.
EOF
