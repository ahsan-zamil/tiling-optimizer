@echo off
echo ================================
echo Building Backend...
echo ================================
cd backend
call mvn clean install -DskipTests
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Maven build failed!
    echo Please ensure Maven is installed and in your PATH.
    pause
    exit /b %errorlevel%
)
echo.
echo ================================
echo Build successful!
echo ================================
pause
