@echo off
REM Start Appium with ANDROID_HOME set

echo ========================================
echo Starting Appium with Android SDK
echo ========================================
echo.

REM Set environment variables for this session
set ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk
set ANDROID_SDK_ROOT=%LOCALAPPDATA%\Android\Sdk
set PATH=%PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools

REM Add npm global to PATH (where appium is installed)
set PATH=%PATH%;%APPDATA%\npm

echo ANDROID_HOME: %ANDROID_HOME%
echo.

REM Check if Android SDK exists
if not exist "%ANDROID_HOME%\platform-tools\adb.exe" (
    echo ERROR: Android SDK not found at %ANDROID_HOME%
    echo Please install Android Studio first.
    pause
    exit /b 1
)

echo Android SDK found!
echo.

REM Check if appium is installed
where appium >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Appium not found!
    echo Make sure you installed it with: npm install -g appium
    pause
    exit /b 1
)

echo Starting Appium server...
echo.
echo Press Ctrl+C to stop Appium
echo ========================================
echo.

REM Start Appium
appium

pause
