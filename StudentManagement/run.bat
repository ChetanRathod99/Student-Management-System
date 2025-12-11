@echo off
echo ========================================
echo Student Management System
echo ========================================
echo.
echo Step 1: Compiling project...
call mvn clean compile
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo.
echo Step 2: Running application...
call mvn exec:java
pause

