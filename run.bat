@echo off
echo Building and running Stock Management System...

if not exist "build\classes" mkdir build\classes

javac -d build\classes -cp "lib\mysql-connector-j-8.0.32.jar" src\com\univ\DB\*.java src\com\univ\DTO\*.java src\com\univ\DAO\*.java src\com\univ\main\*.java

if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

java -cp "build\classes;lib\mysql-connector-j-8.0.32.jar" com.univ.main.StockMGMT

pause
