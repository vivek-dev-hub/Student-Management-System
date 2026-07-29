@echo off
echo ============================================
echo   Student Management System - Build & Run
echo ============================================
echo.

echo Checking Java...
java -version 2>&1
echo.

echo Compiling...
if exist "lib" (
    javac -cp "lib/*;src" -d bin src/com/sms/**/*.java src/com/sms/*.java 2>&1
) else (
    echo Downloading H2 and MySQL JDBC drivers...
    mkdir lib 2>nul
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar' -OutFile 'lib/h2.jar'" 2>nul
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar' -OutFile 'lib/mysql.jar'" 2>nul
    javac -cp "lib/*;src" -d bin src/com/sms/**/*.java src/com/sms/*.java 2>&1
)

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo.
echo [OK] Compiled successfully!
echo.
echo Running Student Management System...
echo ============================================
java -cp "bin;lib/*" com.sms.StudentManagementApp

pause
