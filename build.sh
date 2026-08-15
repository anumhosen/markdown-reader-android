#!/usr/bin/env bash
set -e

echo "=========================================="
echo " Building Markdown Reader APK"
echo "=========================================="

# Determine Gradle executable
if [ -f "./gradlew" ]; then
    chmod +x ./gradlew
    ./gradlew assembleDebug --no-daemon
elif command -v gradle &> /dev/null; then
    gradle assembleDebug --no-daemon
elif [ -f "C:/Users/anum/.gradle/wrapper/dists/gradle-8.14.3-bin/cv11ve7ro1n3o1j4so8xd9n66/gradle-8.14.3/bin/gradle.bat" ]; then
    "C:/Users/anum/.gradle/wrapper/dists/gradle-8.14.3-bin/cv11ve7ro1n3o1j4so8xd9n66/gradle-8.14.3/bin/gradle.bat" assembleDebug --no-daemon
else
    echo "Error: Gradle executable not found!"
    exit 1
fi

echo ""
echo "✅ Build complete! APK generated at:"
echo "   app/build/outputs/apk/debug/app-debug.apk"
