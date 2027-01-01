#!/data/data/com.termux/files/usr/bin/bash
set -u
printf '[1;35mDROIDNIX DOCTOR[0m
'
printf 'Device architecture: '; uname -m
printf 'Termux prefix: %s
' "${PREFIX:-unknown}"
printf 'Storage: '; df -h "$HOME" | tail -n 1
for tool in proot proot-distro curl tar; do
  if command -v "$tool" >/dev/null 2>&1; then printf '  [OK] %s
' "$tool"; else printf '  [MISSING] %s
' "$tool"; fi
done
printf '
Installed environments:
'
if command -v proot-distro >/dev/null 2>&1; then proot-distro list; else echo "Install with: pkg install proot-distro"; fi
