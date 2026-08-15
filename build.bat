@echo off
echo ==========================================
echo  Building Markdown Reader APK
echo ==========================================

if exist "C:\Users\anum\.gradle\wrapper\dists\gradle-8.14.3-bin\cv11ve7ro1n3o1j4so8xd9n66\gradle-8.14.3\bin\gradle.bat" (
    "C:\Users\anum\.gradle\wrapper\dists\gradle-8.14.3-bin\cv11ve7ro1n3o1j4so8xd9n66\gradle-8.14.3\bin\gradle.bat" assembleDebug
) else (
    gradle assembleDebug
)

echo.
echo Build finished! APK generated at:
echo app\build\outputs\apk\debug\app-debug.apk
