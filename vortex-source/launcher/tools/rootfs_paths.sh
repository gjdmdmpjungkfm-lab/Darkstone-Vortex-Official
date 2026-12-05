#!/usr/bin/env bash
# Scan (and optionally patch) the bundled rootfs for hard-coded "com.winlator" package paths.
# usage:  bash launcher/tools/rootfs_paths.sh scan    # only report
#         bash launcher/tools/rootfs_paths.sh patch   # rewrite TEXT files, repack rootfs.tzst, report binaries
# Run in CI after the upstream checkout and before ./gradlew.
set -euo pipefail

MODE="${1:-scan}"
ASSET="upstream/app/app/src/main/assets/rootfs.tzst"
OLD="com.winlator"
NEW="com.darkstone.vortex"

[ -f "$ASSET" ] || { echo "Missing $ASSET"; exit 1; }
sudo apt-get install -y zstd >/dev/null 2>&1 || true

WORK="$(mktemp -d)"
echo "Extracting $ASSET ..."
sudo tar -I zstd -xf "$ASSET" -C "$WORK" --numeric-owner
echo "Extracted size: $(sudo du -sh "$WORK" | cut -f1)"

sudo grep -rlU "$OLD" "$WORK" 2>/dev/null | sed "s#^$WORK/##" | sort > /tmp/all_hits.txt || true
: > /tmp/text_hits.txt
: > /tmp/bin_hits.txt
while IFS= read -r f; do
  [ -n "$f" ] || continue
  if sudo grep -qI "$OLD" "$WORK/$f" 2>/dev/null; then echo "$f" >> /tmp/text_hits.txt; else echo "$f" >> /tmp/bin_hits.txt; fi
done < /tmp/all_hits.txt

echo "=== rootfs files mentioning $OLD ==="
echo "text files:   $(wc -l < /tmp/text_hits.txt)"
echo "binary files: $(wc -l < /tmp/bin_hits.txt)"
echo "--- text (first 60) ---";   head -n 60 /tmp/text_hits.txt
echo "--- binary (first 60) ---"; head -n 60 /tmp/bin_hits.txt
echo "--- sample text matches ---"
head -n 15 /tmp/text_hits.txt | while IFS= read -r f; do
  echo "[$f]"; sudo grep -aoI ".\{0,40\}$OLD.\{0,60\}" "$WORK/$f" 2>/dev/null | head -n 2
done

if [ "$MODE" = "patch" ]; then
  while IFS= read -r f; do
    [ -n "$f" ] || continue
    sudo sed -i "s#${OLD}#${NEW}#g" "$WORK/$f"
  done < /tmp/text_hits.txt
  echo "Patched $(wc -l < /tmp/text_hits.txt) text files. Repacking ..."
  sudo tar -I 'zstd -10 -T0' --numeric-owner -cf "$ASSET.new" -C "$WORK" .
  sudo mv "$ASSET.new" "$ASSET"
  sudo chown "$(id -u):$(id -g)" "$ASSET"
  if [ -s /tmp/bin_hits.txt ]; then
    echo "WARNING: binary files still contain $OLD and cannot be rewritten (new id is longer). See list above."
  fi
fi
