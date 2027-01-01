#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
for file in "$ROOT"/scripts/termux/*.sh "$ROOT"/scripts/publish-termux.sh "$ROOT"/scripts/fetch-linux-icon.sh; do
  bash -n "$file"
  printf '[OK] %s\n' "${file#$ROOT/}"
done
