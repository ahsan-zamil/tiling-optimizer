@echo off
echo ================================
echo Starting Backend with IntelliJ Maven
echo ================================
cd backend

REM Try to find IntelliJ's Maven
set "INTELLIJ_MAVEN=C:\Program Files\JetBrains\IntelliJ IDEA Community Edition\plugins\maven\lib\maven3\bin\mvn.cmd"
if exist "%INTELLIJ_MAVEN%" (
    echo Using IntelliJ IDEA Maven...
    "%INTELLIJ_MAVEN%" spring-boot:run
    goto :end
)

set "INTELLIJ_MAVEN=C:\Program Files\JetBrains\IntelliJ IDEA\plugins\maven\lib\maven3\bin\mvn.cmd"
if exist "%INTELLIJ_MAVEN%" (
    echo Using IntelliJ IDEA Maven...
    "%INTELLIJ_MAVEN%" spring-boot:run
    goto :end
)

REM Try regular Maven
where mvn >nul 2>nul
if %errorlevel% equ 0 (
    echo Using system Maven...
    mvn spring-boot:run
    goto :end
)

echo.
echo ERROR: Maven not found!
echo.
echo Option 1: Open IntelliJ IDEA
echo   - Open this folder as a project
echo   - Find TilingOptimizerApplication.java
echo   - Right-click and select "Run"
echo.
echo Option 2: Install Maven
echo   - Download from: https://maven.apache.org/download.cgi
echo   - Add to PATH
echo.
pause

:end
