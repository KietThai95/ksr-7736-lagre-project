@echo off
REM Batch script to generate test classes for Katalon compilation stress testing
REM Run this from the Katalon project root directory
REM 
REM Usage:
REM   generate_test_classes.bat [totalClasses] [classesPerPackage] [crossDepClasses] [problematicClasses]
REM
REM Examples:
REM   generate_test_classes.bat                    (Default: 10000 classes)
REM   generate_test_classes.bat 5000              (Generate 5000 classes)
REM   generate_test_classes.bat 1000 50           (1000 classes, 50 per package)
REM   generate_test_classes.bat 500 25 10 20      (Custom configuration)

set TOTAL_CLASSES=%1
set CLASSES_PER_PACKAGE=%2
set CROSS_DEP_CLASSES=%3
set PROBLEMATIC_CLASSES=%4

REM Set defaults if no parameters provided
if "%TOTAL_CLASSES%"=="" set TOTAL_CLASSES=10000
if "%CLASSES_PER_PACKAGE%"=="" set CLASSES_PER_PACKAGE=100
if "%CROSS_DEP_CLASSES%"=="" set CROSS_DEP_CLASSES=50
if "%PROBLEMATIC_CLASSES%"=="" set PROBLEMATIC_CLASSES=100

echo.
echo ========================================
echo Katalon Compilation Stress Test Generator
echo ========================================
echo.
echo Configuration:
echo - Total Classes: %TOTAL_CLASSES%
echo - Classes Per Package: %CLASSES_PER_PACKAGE%
echo - Cross Dependency Classes: %CROSS_DEP_CLASSES%
echo - Problematic Import Classes: %PROBLEMATIC_CLASSES%
echo.

REM Check if we're in the right directory
if not exist "katalon-gen3-qengineer-automation.prj" (
    echo Error: Please run this script from the Katalon project root directory
    pause
    exit /b 1
)

echo This will generate %TOTAL_CLASSES% test classes to stress test compilation.
echo This may take several minutes and use significant disk space.
echo.
set /p continue="Do you want to continue? (y/N): "

if /i not "%continue%"=="y" (
    echo Operation cancelled.
    pause
    exit /b 0
)

echo.
echo Cleaning previous generated files...
if exist "Keywords\generated" rmdir /s /q "Keywords\generated"
if exist "Test Cases\Generated" rmdir /s /q "Test Cases\Generated"
if exist "Test Suites\Generated" rmdir /s /q "Test Suites\Generated"
if exist "bin" rmdir /s /q "bin"

echo.
echo Generating test classes...
echo This may take a few minutes...

REM Try to run with Groovy, passing parameters
groovy generate_test_classes.groovy %TOTAL_CLASSES% %CLASSES_PER_PACKAGE% %CROSS_DEP_CLASSES% %PROBLEMATIC_CLASSES%

if %errorlevel% neq 0 (
    echo.
    echo Error: Could not run Groovy script.
    echo Please ensure Groovy is installed or run the PowerShell version:
    echo   .\generate_test_classes.ps1
    echo.
    echo Alternatively, you can run the Groovy script manually in Katalon Studio:
    echo   1. Open Katalon Studio
    echo   2. Open Script Console (Window ^> Script Console^)
    echo   3. Load and run generate_test_classes.groovy
    pause
    exit /b 1
)

echo.
echo Generation completed successfully!
echo.
echo Instructions for reproducing compilation issues:
echo ================================================
echo.
echo 1. Open Katalon Studio and refresh the project
echo 2. Go to Project ^> Clean to clear cached compilation
echo 3. Try running the 'RA - Smoke Test' suite immediately after cleaning
echo 4. Monitor for compilation errors in Console/Log Viewer
echo.
echo Ways to increase chances of reproducing the issue:
echo - Run tests immediately after Project ^> Clean
echo - Run multiple test suites simultaneously
echo - Close and reopen Katalon Studio between runs
echo - Run while system is under memory pressure
echo.
echo To clean up generated files, delete:
echo - Keywords\generated folder
echo - Test Cases\Generated folder
echo - Test Suites\Generated folder
echo.
pause
