@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
echo Compiling Guessing Game...
javac -d out src\guessinggame\*.java
if errorlevel 1 (
    echo BUILD FAILED.
    pause
    exit /b 1
)
echo Build OK.
endlocal
