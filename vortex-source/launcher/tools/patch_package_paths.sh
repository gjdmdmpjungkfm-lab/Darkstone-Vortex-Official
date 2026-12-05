#!/usr/bin/env bash
# Winlator hard-codes "/data/data/com.winlator/..." in native renderers and in AppUtils.
# Darkstone Vortex uses applicationId com.darkstone.vortex, so those paths do not exist
# and graphics/X11 sockets never come up (container hangs on loading or never starts).
# Run after the upstream checkout and before ./gradlew:  bash launcher/tools/patch_package_paths.sh
set -euo pipefail

APP=upstream/app/app/src/main
NEW=com.darkstone.vortex
FILES=(
  "$APP/cpp/winlator/include/winlator.h"
  "$APP/cpp/vortekrenderer/include/vortek.h"
  "$APP/cpp/gladiorenderer/include/gladio.h"
  "$APP/java/com/winlator/core/AppUtils.java"
)

for f in "${FILES[@]}"; do
  [ -f "$f" ] || { echo "Missing file: $f"; exit 1; }
  grep -q "/data/data/com\.winlator/" "$f" || { echo "Path anchor not found in $f"; exit 1; }
  sed -i "s#/data/data/com\.winlator/#/data/data/${NEW}/#g" "$f"
  echo "patched $f"
done

echo "--- remaining hard-coded paths (should be empty) ---"
grep -rn "data/com\.winlator" "$APP/cpp" "$APP/java" || true
