@echo off
setlocal
cd /d "%~dp0"
javac -d out src/*.java tests/*.java
if errorlevel 1 goto failed
java -cp out RegistryTests
if errorlevel 1 goto failed
pause
exit /b 0
:failed
echo Tests failed. Check the error above and your JDK installation.
pause
exit /b 1
