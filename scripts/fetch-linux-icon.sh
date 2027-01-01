#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DEST="$ROOT/assets/icons/tux.svg"
URL="https://upload.wikimedia.org/wikipedia/commons/3/35/Tux.svg"
command -v curl >/dev/null 2>&1 || { echo "curl is required (pkg install curl)." >&2; exit 1; }
curl -fL --retry 3 --retry-delay 2 "$URL" -o "$DEST"
echo "Downloaded: $DEST"
echo "Attribution and reuse terms: https://commons.wikimedia.org/wiki/File:Tux.svg"
