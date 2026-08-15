@echo off
echo ==========================================
echo  Building and Deploying Markdown Reader
echo ==========================================

call build.bat

set ADB="C:\Users\anum\AppData\Local\Android\Sdk\platform-tools\adb.exe"

echo.
echo Installing APK onto connected device...
%ADB% install -r app\build\outputs\apk\debug\app-debug.apk

echo.
echo Launching Markdown Reader on device...
%ADB% shell am start -n com.anumhosen.markdownreader/.MainActivity

echo.
echo Markdown Reader is now running on your device!
