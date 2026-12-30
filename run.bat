@echo off
setlocal
cd /d "%~dp0"
if not exist out\guessinggame\GuessingGameApp.class call build.bat
java -cp out guessinggame.GuessingGameApp
endlocal
