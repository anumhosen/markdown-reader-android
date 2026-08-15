@echo off
echo ==========================================
echo  Compiling Markdown Reader Sources
echo ==========================================

if exist "C:\Users\anum\.gradle\wrapper\dists\gradle-8.14.3-bin\cv11ve7ro1n3o1j4so8xd9n66\gradle-8.14.3\bin\gradle.bat" (
    "C:\Users\anum\.gradle\wrapper\dists\gradle-8.14.3-bin\cv11ve7ro1n3o1j4so8xd9n66\gradle-8.14.3\bin\gradle.bat" compileDebugSources
) else (
    gradle compileDebugSources
)

echo.
echo Compilation finished!
