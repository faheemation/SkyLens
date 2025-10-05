@echo off
echo Setting up Java environment for SkyLens...

REM Set JAVA_HOME to Android Studio's JDK
set JAVA_HOME=C:\Program Files\Android\Android Studio\jbr

REM Add Java to PATH
set PATH=%JAVA_HOME%\bin;%PATH%

echo Java environment set successfully!
echo JAVA_HOME: %JAVA_HOME%

echo.
echo Building SkyLens app (skipping lint)...
call gradlew.bat assembleDebug -x lint

echo.
echo Build completed!
pause
