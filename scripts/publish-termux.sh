#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail

REPO_NAME="${1:-DroidNix}"
VISIBILITY="${2:-public}"
case "$VISIBILITY" in
  public|private) ;;
  *) echo "Usage: $0 [repo-name] [public|private]" >&2; exit 2 ;;
esac

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

pkg install -y git gh
if ! gh auth status >/dev/null 2>&1; then
  echo "GitHub CLI is not authenticated. Run: gh auth login" >&2
  exit 1
fi

OWNER="$(gh api user --jq .login)"
OWNER_ID="$(gh api user --jq .id)"
git config user.name "$OWNER"
git config user.email "${OWNER_ID}+${OWNER}@users.noreply.github.com"

if [ ! -d .git ]; then
  git init -b main
fi
git branch -M main
git add .
if ! git diff --cached --quiet; then
  git commit -m "Initial DroidNix Android Linux manager"
fi

FULL_NAME="${OWNER}/${REPO_NAME}"
if gh repo view "$FULL_NAME" >/dev/null 2>&1; then
  echo "Repository $FULL_NAME already exists; pushing main."
  git remote remove origin 2>/dev/null || true
  git remote add origin "https://github.com/${FULL_NAME}.git"
  git push -u origin main
else
  echo "Creating ${FULL_NAME} (${VISIBILITY})..."
  git remote remove origin 2>/dev/null || true
  gh repo create "$FULL_NAME" "--${VISIBILITY}" --source=. --remote=origin --push \
    --description "An Android Linux environment manager powered by Kotlin, Java, C++ and Termux."
fi

echo "Published: $(gh repo view "$FULL_NAME" --json url --jq .url)"
