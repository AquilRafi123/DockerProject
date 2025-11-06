@echo off

echo Checking Docker...
docker info >nul 2>&1

IF %ERRORLEVEL% NEQ 0 (
    echo Starting Docker Desktop...
    start "" "C:\Program Files\Docker\Docker\Docker Desktop.exe"
    timeout /t 20 >nul
)



cd /d D:\EclipseProjectsandWorkspace\IndividualSimpleMavenProject\DockerProject
docker-compose up -d