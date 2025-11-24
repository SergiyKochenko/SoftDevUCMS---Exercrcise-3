@echo off
REM UCMS Unit Testing - Simple Batch Script
echo ========================================
echo UCMS Unit Testing Setup
echo ========================================
echo.

set PROJECT_ROOT=%~dp0
set LIB_DIR=%PROJECT_ROOT%lib
set SRC_DIR=%PROJECT_ROOT%src
set TEST_DIR=%PROJECT_ROOT%test
set OUT_DIR=%PROJECT_ROOT%out
set TEST_OUT_DIR=%PROJECT_ROOT%test-out

REM Create directories
echo Creating directories...
if not exist "%LIB_DIR%" mkdir "%LIB_DIR%"
if not exist "%OUT_DIR%" mkdir "%OUT_DIR%"
if not exist "%TEST_OUT_DIR%" mkdir "%TEST_OUT_DIR%"
echo [OK] Directories created
echo.

REM Check for JUnit
set JUNIT_JAR=%LIB_DIR%\junit-platform-console-standalone-1.10.1.jar
if not exist "%JUNIT_JAR%" (
    echo JUnit not found. Please download manually from:
    echo https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar
    echo.
    echo Save it to: %LIB_DIR%\junit-platform-console-standalone-1.10.1.jar
    echo Then run this script again.
    pause
    exit /b 1
)
echo [OK] JUnit found
echo.

REM Compile source code
echo Compiling source code...
dir /s /b "%SRC_DIR%\*.java" > sources.txt
javac -encoding UTF-8 -d "%OUT_DIR%" @sources.txt
if errorlevel 1 (
    echo [ERROR] Source compilation failed
    del sources.txt
    pause
    exit /b 1
)
del sources.txt
echo [OK] Source code compiled
echo.

REM Compile test code
echo Compiling test code...
dir /s /b "%TEST_DIR%\*.java" > tests.txt
javac -encoding UTF-8 -cp "%JUNIT_JAR%;%OUT_DIR%" -d "%TEST_OUT_DIR%" @tests.txt
if errorlevel 1 (
    echo [ERROR] Test compilation failed
    del tests.txt
    pause
    exit /b 1
)
del tests.txt
echo [OK] Test code compiled
echo.

REM Run tests
echo ========================================
echo Running Unit Tests
echo ========================================
echo.

java -jar "%JUNIT_JAR%" --class-path "%OUT_DIR%;%TEST_OUT_DIR%" --scan-class-path

echo.
echo ========================================
echo Testing Complete
echo ========================================
echo.

if errorlevel 1 (
    echo [WARNING] Some tests failed
) else (
    echo [OK] All tests passed!
)

pause
