#!/usr/bin/env bash
set -e

ADB_BIN="adb"
if ! command -v adb &> /dev/null; then
    if [ -f "C:/Users/anum/AppData/Local/Android/Sdk/platform-tools/adb.exe" ]; then
        ADB_BIN="C:/Users/anum/AppData/Local/Android/Sdk/platform-tools/adb.exe"
    elif [ -f "$HOME/AppData/Local/Android/Sdk/platform-tools/adb.exe" ]; then
        ADB_BIN="$HOME/AppData/Local/Android/Sdk/platform-tools/adb.exe"
    fi
fi

echo "=========================================="
echo " Building and Deploying Markdown Reader"
echo "=========================================="

./build.sh

APK_PATH="app/build/outputs/apk/debug/app-debug.apk"

if [ ! -f "$APK_PATH" ]; then
    echo "Error: APK file not found at $APK_PATH"
    exit 1
fi

echo ""
echo "📱 Installing APK onto connected device..."
"$ADB_BIN" install -r "$APK_PATH"

echo ""
echo "🚀 Launching Markdown Reader on device..."
"$ADB_BIN" shell am start -n "com.anumhosen.markdownreader/.MainActivity"

echo ""
echo "✅ Markdown Reader is now running on your device!"
