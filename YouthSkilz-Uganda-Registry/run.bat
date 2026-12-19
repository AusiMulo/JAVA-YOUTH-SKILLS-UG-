@echo off
setlocal
cd /d "%~dp0"
javac -d out src/*.java
if errorlevel 1 goto failed
java -cp out Main
pause
exit /b 0
:failed
echo Compilation failed. Check that JDK 17+ is installed and on PATH.
pause
exit /b 1
