@echo off
REM Student Management System - Build and Run Script (Windows)

echo.
echo ================================
echo Student Management System v1.0
echo ================================
echo.

cd /d "%~dp0src"

echo Compiling Java files...
javac *.java

if %errorlevel% equ 0 (
    echo.
    echo [OK] Compilation successful!
    echo.
    echo Running Student Management System...
    echo ================================
    java StudentManagementSystem
) else (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)
