@echo off
cd /d "%~dp0GeometryLibrary"
call mvnw.cmd clean install -q
if errorlevel 1 exit /b 1

cd /d "%~dp0GeometryApp"
call mvnw.cmd clean package exec:java -q
