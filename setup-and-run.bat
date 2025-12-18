@echo off
echo ========================================
echo Nursery School Management System
echo ========================================
echo.
echo Step 1: Downloading Maven dependencies...
call mvnw.cmd dependency:resolve
if errorlevel 1 (
    echo.
    echo Maven wrapper not found. Using system Maven...
    mvn dependency:resolve
    if errorlevel 1 (
        echo ERROR: Maven not found. Please install Maven or use IntelliJ's built-in Maven.
        pause
        exit /b 1
    )
)
echo.
echo Step 2: Running application with JavaFX...
call mvnw.cmd clean javafx:run
if errorlevel 1 (
    echo.
    echo Maven wrapper failed. Using system Maven...
    mvn clean javafx:run
    if errorlevel 1 (
        echo ERROR: Failed to run application.
        echo.
        echo Please try running from IntelliJ IDEA:
        echo 1. Open Terminal in IntelliJ (View -^> Tool Windows -^> Terminal)
        echo 2. Run: mvn clean javafx:run
        pause
        exit /b 1
    )
)
pause

