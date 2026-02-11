@echo off
REM MediSync Gradle Wrapper Setup Script for Windows
REM This batch file helps with initial setup

echo ================================
echo MediSync Gradle Wrapper Setup
echo ================================
echo.
echo Checking environment...

REM Check if Java is installed
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java and add it to PATH
    pause
    exit /b 1
)

echo ✓ Java found
echo.
echo Next steps:
echo 1. Open the project in Android Studio
echo 2. Wait for Gradle sync to complete
echo 3. Download google-services.json from Firebase Console
echo 4. Place google-services.json in app/ directory
echo 5. Run: gradlew build
echo 6. Click Run in Android Studio to launch on emulator
echo.
echo For detailed instructions, see SETUP_GUIDE.md
echo.
pause
