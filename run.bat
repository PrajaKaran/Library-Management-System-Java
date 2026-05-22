@echo off
echo Compiling Library Management System...
if not exist bin mkdir bin
javac -d bin src/com/librarysystem/exceptions/*.java src/com/librarysystem/models/*.java src/com/librarysystem/utils/*.java src/com/librarysystem/services/*.java src/com/librarysystem/main/*.java
if %errorlevel% neq 0 (
    echo Compilation failed.
    pause
    exit /b %errorlevel%
)
echo Compilation successful. Running the application...
java -cp bin com.librarysystem.main.Main
pause
