#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
DISTRO="${1:-}"
if [ -z "$DISTRO" ]; then echo "Usage: $0 <distro-id>" >&2; exit 2; fi
printf 'This permanently deletes the %s root filesystem and its files.
Type DELETE to continue: ' "$DISTRO"
read -r CONFIRM
[ "$CONFIRM" = "DELETE" ] || { echo "Cancelled."; exit 0; }
proot-distro remove "$DISTRO"
