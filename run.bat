@echo off
echo Compiling project...
javac -encoding UTF-8 main\Main.java model\*.java service\*.java ui\*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)
echo Compilation successful.
echo Starting application...
java main.Main
pause
