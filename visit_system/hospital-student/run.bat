@echo off
chcp 65001 >nul
title Ostomy Backend Service

echo ==========================================
echo        Ostomy Service Launcher
echo ==========================================
echo.

echo [Step 1] MySQL Configuration
echo ------------------------------------------
set /p DB_ADDR=MySQL Host (default: 127.0.0.1):
if "%DB_ADDR%"=="" set DB_ADDR=127.0.0.1

set /p DB_PORT=MySQL Port (default: 3306):
if "%DB_PORT%"=="" set DB_PORT=3306

set /p DB_NAME=Database Name (default: stoma):
if "%DB_NAME%"=="" set DB_NAME=stoma

set /p DB_USER=MySQL Username (default: root):
if "%DB_USER%"=="" set DB_USER=root

set /p DB_PWD=MySQL Password (default: 123456):
if "%DB_PWD%"=="" set DB_PWD=123456

echo.
echo [Step 2] Redis Configuration
echo ------------------------------------------
set /p REDIS_ADDR=Redis Host (default: 127.0.0.1):
if "%REDIS_ADDR%"=="" set REDIS_ADDR=127.0.0.1

set /p REDIS_PORT=Redis Port (default: 6379):
if "%REDIS_PORT%"=="" set REDIS_PORT=6379

set /p REDIS_PWD=Redis Password (default: stoma123@):
if "%REDIS_PWD%"=="" set REDIS_PWD=stoma123@

echo.
echo [Step 3] Server Port
echo ------------------------------------------
set /p SERVER_PORT=Service Port (default: 8080):
if "%SERVER_PORT%"=="" set SERVER_PORT=8080

echo.
echo ==========================================
echo  Configuration Summary
echo ==========================================
echo  MySQL:   %DB_ADDR%:%DB_PORT%/%DB_NAME% (user: %DB_USER%)
echo  Redis:   %REDIS_ADDR%:%REDIS_PORT%
echo  Service: http://localhost:%SERVER_PORT%
echo ==========================================
echo.
echo Starting service, please wait...
echo.

cd /d "%~dp0"
java -jar target\ostomy.jar

echo.
echo Service stopped.
pause
