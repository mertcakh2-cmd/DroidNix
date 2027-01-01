#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
printf '
[1;35m  DROIDNIX / TERMUX BOOTSTRAP[0m

'
if [ -z "${PREFIX:-}" ] || [ ! -d "$PREFIX" ]; then
  echo "Run this script inside Termux, not in a regular Android shell." >&2
  exit 1
fi
pkg update -y
pkg install -y proot-distro
printf '
Runtime ready. Available images:
'
proot-distro list
