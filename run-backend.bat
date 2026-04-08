@echo off
setlocal enabledelayedexpansion

REM Set Maven home directory
set MAVEN_HOME=%USERPROFILE%\.maven\apache-maven-3.8.1
set PATH=%MAVEN_HOME%\bin;%PATH%

REM Check if Maven is already installed
if exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo Maven found at %MAVEN_HOME%
    goto RUNAPP
)

echo Downloading Maven 3.8.1...
set MAVEN_URL=https://archive.apache.org/dist/maven/maven-3/3.8.1/binaries/apache-maven-3.8.1-bin.zip
set MAVEN_ZIP=%USERPROFILE%\maven.zip

REM Download Maven using PowerShell
powershell -Command "^
  [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; ^
  Write-Host 'Downloading Maven from: %MAVEN_URL%'; ^
  $progressPreference = 'Continue'; ^
  Invoke-WebRequest -Uri '%MAVEN_URL%' -OutFile '%MAVEN_ZIP%' -Verbose; ^
  Write-Host 'Download completed'
" || goto DOWNLOAD_FAILED

echo Extracting Maven...
powershell -Command "^
  Expand-Archive -Path '%MAVEN_ZIP%' -DestinationPath '%USERPROFILE%\.maven' -Force; ^
  Remove-Item '%MAVEN_ZIP%' -Force; ^
  Write-Host 'Maven extracted to %MAVEN_HOME%'
"

:RUNAPP
echo Starting AgriConnect Backend...
echo.
echo Maven Home: %MAVEN_HOME%
mvn --version
echo.
cd /d "%~dp0backend" 2>nul || (
    if exist "backend" (
        cd backend
    )
)
echo Running Spring Boot application on port 8080...
call mvn clean spring-boot:run
goto END

:DOWNLOAD_FAILED
echo.
echo ERROR: Failed to download Maven!
echo.
echo Please download Maven manually from: https://maven.apache.org/download.cgi
echo Extract it to: %MAVEN_HOME%
echo Then run this batch file again.
exit /b 1

:END
endlocal
