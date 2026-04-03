@echo off
echo Compiling Car Check Application...
if not exist "bin" mkdir bin
javac -d bin -cp "lib/sqlite-jdbc.jar;lib/flatlaf.jar;src" src/Main.java src/dao/*.java src/models/*.java src/ui/*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Starting User Interface...
java -cp "lib/sqlite-jdbc.jar;lib/flatlaf.jar;bin" Main
pause
