@echo off
echo ============================================
echo   Compiling My Tasks - To-Do List App
echo ============================================

REM Create output directory if it doesn't exist
if not exist out mkdir out

REM Compile all Java source files
javac -d out src\todoapp\*.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo [OK] Compilation successful!
echo.
echo ============================================
echo   Running Application...
echo ============================================

REM Run the application
java -cp out todoapp.Main

