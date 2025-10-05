@echo off
echo Setting up Java environment for SkyLens...

REM Set JAVA_HOME to Android Studio's JDK
set JAVA_HOME=C:\Program Files\Android\Android Studio\jbr

REM Add Java to PATH
set PATH=%JAVA_HOME%\bin;%PATH%

echo Java environment set successfully!
echo JAVA_HOME: %JAVA_HOME%

echo.
echo Installing and running SkyLens app...
call gradlew.bat installDebug

echo.
echo App installed successfully!
echo You can now run the SkyLens app on your device/emulator
pause
