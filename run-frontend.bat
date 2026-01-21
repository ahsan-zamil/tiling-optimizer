@echo off
echo ================================
echo Starting Frontend...
echo ================================
echo Installing dependencies...
cd frontend
call npm install
if %errorlevel% neq 0 (
    echo.
    echo ERROR: npm install failed!
    pause
    exit /b %errorlevel%
)
echo.
echo Starting development server...
echo Frontend will run on http://localhost:3000
echo ================================
call npm run dev
