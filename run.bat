@echo off
echo ========================================
echo Nursery School Management System
echo ========================================
echo.
echo Ensuring Maven dependencies are downloaded...
call mvn dependency:resolve >nul 2>&1
echo.
echo Running application...
call mvn clean javafx:run
if errorlevel 1 (
    echo.
    echo ========================================
    echo ERROR: Failed to run application
    echo ========================================
    echo.
    echo Please ensure:
    echo 1. Maven is installed and in PATH
    echo 2. Java 17+ is installed
    echo 3. Dependencies are downloaded
    echo.
    echo Try running from IntelliJ Terminal:
    echo   mvn clean javafx:run
    echo.
    pause
    exit /b 1
)
pause

