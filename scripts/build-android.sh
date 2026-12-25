#!/usr/bin/env bash
set -euo pipefail

# Build Legion Pulse v16.2 Universal Android / Googlebook APK (Intel x86_64 + Snapdragon arm64-v8a)
ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
ANDROID_DIR="$ROOT_DIR/android"
ASSETS_DIR="$ANDROID_DIR/app/src/main/assets"
OUT_APK="$ROOT_DIR/Legion-Pulse-v16.2-Android-Googlebook.apk"

echo "==> [1/3] Staging docs/index.html into android/app/src/main/assets/..."
test -f "$ROOT_DIR/docs/index.html" || { echo "ERROR: docs/index.html not found"; exit 1; }
rm -rf "$ASSETS_DIR"
mkdir -p "$ASSETS_DIR"
cp "$ROOT_DIR/docs/index.html" "$ASSETS_DIR/index.html"

echo "==> [2/3] Assembling Universal Android APK via Gradle..."
cd "$ANDROID_DIR"
chmod +x ./gradlew
./gradlew assembleDebug --no-daemon

echo "==> [3/3] Verifying universal ABI support (x86_64 + arm64-v8a)..."
DEBUG_APK="$ANDROID_DIR/app/build/outputs/apk/debug/app-debug.apk"
test -f "$DEBUG_APK" || { echo "ERROR: APK not found at $DEBUG_APK"; exit 1; }

if unzip -l "$DEBUG_APK" | grep -qE 'lib/.*\.so$'; then
  echo "Detected native .so libraries — verifying both x86_64 and arm64-v8a exist..."
  unzip -l "$DEBUG_APK" | grep -q 'lib/x86_64/' || { echo "ERROR: Missing x86_64 ABI!"; exit 1; }
  unzip -l "$DEBUG_APK" | grep -q 'lib/arm64-v8a/' || { echo "ERROR: Missing arm64-v8a ABI!"; exit 1; }
else
  echo "Verified: Zero native .so libraries -> 100% universal native execution on Intel x86_64 and Snapdragon arm64-v8a."
fi

cp "$DEBUG_APK" "$OUT_APK"
echo ""
echo "✅ Built universal APK: $OUT_APK ($(du -h "$OUT_APK" | cut -f1))"
