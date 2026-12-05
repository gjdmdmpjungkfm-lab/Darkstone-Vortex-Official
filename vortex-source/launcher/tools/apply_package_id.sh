#!/usr/bin/env bash
# Re-brand the Winlator package id everywhere it is hard-coded, so the app can live under its own
# applicationId and still launch containers.
#
# Winlator's rootfs and native code hard-code "/data/data/com.winlator/...". Executables inside the
# rootfs cannot be rewritten to a LONGER string, so the new id must have EXACTLY the same length
# as "com.winlator" (12 characters). Default: com.dsvortex  (12 chars).
#
# usage (CI, after upstream checkout + identity step, before ./gradlew):
#   bash launcher/tools/apply_package_id.sh            # uses com.dsvortex
#   bash launcher/tools/apply_package_id.sh com.abcdefghi   # any 12-char id
set -euo pipefail

OLD="com.winlator"
NEW="${1:-com.dsvortex}"
if [ "${#OLD}" -ne "${#NEW}" ]; then
  echo "New package id must be exactly ${#OLD} characters (got ${#NEW}: $NEW)"; exit 1
fi

APP=upstream/app/app/src/main
ASSETS="$APP/assets"

echo "== 1/2 native sources and AppUtils =="
SOURCES=(
  "$APP/cpp/winlator/include/winlator.h"
  "$APP/cpp/vortekrenderer/include/vortek.h"
  "$APP/cpp/gladiorenderer/include/gladio.h"
  "$APP/java/com/winlator/core/AppUtils.java"
)
for f in "${SOURCES[@]}"; do
  [ -f "$f" ] || { echo "Missing file: $f"; exit 1; }
  grep -q "/data/data/com\.winlator/" "$f" || { echo "Path anchor not found in $f"; exit 1; }
  sed -i "s#/data/data/com\.winlator/#/data/data/${NEW}/#g" "$f"
  echo "patched ${f#upstream/app/app/src/main/}"
done

echo "== 2/2 asset archives (*.tzst) =="
sudo apt-get install -y zstd >/dev/null 2>&1 || true
PATCHED=0
while IFS= read -r archive; do
  [ -n "$archive" ] || continue
  rel="${archive#$ASSETS/}"
  W="$(mktemp -d)"
  if ! sudo tar -I zstd -xf "$archive" -C "$W" --numeric-owner 2>/dev/null; then
    echo "skip (cannot extract): $rel"; sudo rm -rf "$W"; continue
  fi
  files="$( (sudo grep -rlU -F "$OLD" "$W" 2>/dev/null || true) | wc -l)"
  links="$( (sudo find "$W" -type l -lname "*$OLD*" 2>/dev/null || true) | wc -l)"
  if [ "$files" -eq 0 ] && [ "$links" -eq 0 ]; then
    echo "clean:    $rel"; sudo rm -rf "$W"; continue
  fi
  echo "patching: $rel  (files with $OLD: $files, symlinks: $links)"
  (sudo grep -rlU -F "$OLD" "$W" 2>/dev/null || true) | while IFS= read -r f; do
    sudo env LC_ALL=C perl -pi -e "s/\Q$OLD\E/$NEW/g" "$f"
  done
  (sudo find "$W" -type l -lname "*$OLD*" -print0 2>/dev/null || true) | while IFS= read -r -d '' l; do
    t="$(sudo readlink "$l")"
    sudo ln -sfn "${t//$OLD/$NEW}" "$l"
  done
  sudo tar -I 'zstd -10 -T0' --numeric-owner -cf "$archive.new" -C "$W" .
  sudo mv "$archive.new" "$archive"
  sudo chown "$(id -u):$(id -g)" "$archive"
  sudo rm -rf "$W"
  PATCHED=$((PATCHED + 1))
done < <(find "$ASSETS" -type f -name '*.tzst' | sort)

echo "== done: $PATCHED archive(s) rewritten, package id: $OLD -> $NEW =="
echo "Other archive types that were NOT scanned:"
find "$ASSETS" -type f \( -name '*.txz' -o -name '*.tar.*' -o -name '*.zip' \) | sed "s#^$ASSETS/#  #" || true
