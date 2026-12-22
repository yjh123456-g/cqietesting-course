@echo off
chcp 65001 >nul
title Ostomy Project Launcher

:: Resolve project root (where this bat lives)
set "PROJECT_ROOT=%~dp0"
set "PROJECT_ROOT=%PROJECT_ROOT:~0,-1%"

set "NGINX_DIR=%PROJECT_ROOT%\nginx-1.30.1\nginx-1.30.1"
set "NGINX_EXE=%NGINX_DIR%\nginx.exe"
set "NGINX_CONF=%NGINX_DIR%\conf\nginx_generated.conf"
set "DIST_DIR=%PROJECT_ROOT%\dist"
set "BACKEND_DIR=%PROJECT_ROOT%\hospital-student"
set "JAR_FILE=%BACKEND_DIR%\target\ostomy.jar"

:: Validate paths
if not exist "%NGINX_EXE%" (
    echo [ERROR] nginx.exe not found: %NGINX_EXE%
    pause & exit /b 1
)
if not exist "%DIST_DIR%" (
    echo [ERROR] dist folder not found: %DIST_DIR%
    pause & exit /b 1
)
if not exist "%JAR_FILE%" (
    echo [ERROR] ostomy.jar not found: %JAR_FILE%
    pause & exit /b 1
)

echo ==========================================
echo        Ostomy Project Launcher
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

:: Replace forward slashes in path for nginx config
set "DIST_DIR_NGINX=%DIST_DIR:\=/%"

:: Generate nginx config with correct absolute paths
(
echo worker_processes  1;
echo.
echo events {
echo     worker_connections  1024;
echo }
echo.
echo http {
echo     include       mime.types;
echo     default_type  application/octet-stream;
echo     sendfile        on;
echo     keepalive_timeout  65;
echo     gzip  on;
echo     gzip_types text/plain text/css application/json application/javascript text/xml application/xml;
echo.
echo     server {
echo         listen       8091;
echo         server_name  localhost;
echo.
echo         root %DIST_DIR_NGINX%;
echo         index index.html;
echo.
echo         location /static/ {
echo             expires 7d;
echo         }
echo.
echo         location /api/ {
echo             proxy_pass http://127.0.0.1:%SERVER_PORT%/;
echo             proxy_set_header Host $host;
echo             proxy_set_header X-Real-IP $remote_addr;
echo             proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
echo             proxy_connect_timeout 30s;
echo             proxy_read_timeout 120s;
echo             client_max_body_size 10m;
echo         }
echo.
echo         location /upload/ {
echo             proxy_pass http://127.0.0.1:%SERVER_PORT%;
echo         }
echo.
echo         location / {
echo             try_files $uri $uri/ @backend;
echo         }
echo.
echo         location @backend {
echo             proxy_pass http://127.0.0.1:%SERVER_PORT%;
echo             proxy_set_header Host $host;
echo             proxy_set_header X-Real-IP $remote_addr;
echo             proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
echo             proxy_connect_timeout 30s;
echo             proxy_read_timeout 120s;
echo             client_max_body_size 10m;
echo         }
echo.
echo         error_page 500 502 503 504 /50x.html;
echo         location = /50x.html {
echo             root html;
echo         }
echo     }
echo }
) > "%NGINX_CONF%"

echo.
echo ==========================================
echo  Configuration Summary
echo ==========================================
echo  Project: %PROJECT_ROOT%
echo  MySQL:   %DB_ADDR%:%DB_PORT%/%DB_NAME% (user: %DB_USER%)
echo  Redis:   %REDIS_ADDR%:%REDIS_PORT%
echo  Service: http://localhost:%SERVER_PORT%
echo  Frontend: http://localhost:8091 (nginx port 8091)
echo ==========================================
echo.

:: Stop any existing nginx processes
echo Stopping old nginx (if any)...
taskkill /f /im nginx.exe >nul 2>&1

:: Start nginx with generated config
echo Starting nginx...
start "" /b /d "%NGINX_DIR%" "%NGINX_EXE%" -c "%NGINX_CONF%"

:: Wait a moment then verify nginx is running
ping -n 2 127.0.0.1 >nul 2>&1
tasklist /fi "imagename eq nginx.exe" 2>nul | find /i "nginx.exe" >nul
if errorlevel 1 (
    echo [ERROR] Nginx failed to start. Check nginx_generated.conf for errors.
    echo Config file: %NGINX_CONF%
    pause & exit /b 1
)
echo [OK] Nginx started on port 8091

:: Start backend
echo Starting backend...
echo.
cd /d "%BACKEND_DIR%"
java -jar "%JAR_FILE%" --spring.datasource.url="jdbc:mysql://%DB_ADDR%:%DB_PORT%/%DB_NAME%?allowMultiQueries=true&useUnicode=true&characterEncoding=UTF-8&useSSL=false&useAffectedRows=true&allowPublicKeyRetrieval=true" --spring.datasource.username="%DB_USER%" --spring.datasource.password="%DB_PWD%"

:: When backend stops, also stop nginx
echo.
echo Backend stopped, shutting down nginx...
taskkill /f /im nginx.exe >nul 2>&1
echo Done.
pause
