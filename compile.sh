#!/usr/bin/env bash
set -e

echo "=========================================="
echo " Compiling Markdown Reader Sources"
echo "=========================================="

if [ -f "./gradlew" ]; then
    chmod +x ./gradlew
    ./gradlew compileDebugSources --no-daemon
elif command -v gradle &> /dev/null; then
    gradle compileDebugSources --no-daemon
elif [ -f "C:/Users/anum/.gradle/wrapper/dists/gradle-8.14.3-bin/cv11ve7ro1n3o1j4so8xd9n66/gradle-8.14.3/bin/gradle.bat" ]; then
    "C:/Users/anum/.gradle/wrapper/dists/gradle-8.14.3-bin/cv11ve7ro1n3o1j4so8xd9n66/gradle-8.14.3/bin/gradle.bat" compileDebugSources --no-daemon
else
    echo "Error: Gradle executable not found!"
    exit 1
fi

echo ""
echo "✅ Compilation finished successfully!"
