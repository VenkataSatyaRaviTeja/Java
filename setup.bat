@echo off
cls

echo Compiling App.java...
javac App.java

if %errorlevel% equ 0 (
    echo Compilation successful! Running App...
    echo ---------------------------------------

    java App

    echo ---------------------------------------
    echo App closed. Cleaning up...
) else (
    echo.
    echo [ERROR] Compilation failed.
)

:: Delete all .class files recursively from current folder
for /r %%f in (*.class) do del "%%f"

echo All .class files removed.

pause
