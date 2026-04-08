# AgriConnect Backend Runner Script
$ErrorActionPreference = "Continue"

$MAVEN_HOME = Join-Path $env:USERPROFILE ".maven\apache-maven-3.8.1"
$MAVEN_BIN = Join-Path $MAVEN_HOME "bin\mvn.cmd"
$MAVEN_URL = "https://archive.apache.org/dist/maven/maven-3/3.8.1/binaries/apache-maven-3.8.1-bin.zip"
$MAVEN_ZIP = Join-Path $env:USERPROFILE "maven.zip"

Write-Host "=======================================" -ForegroundColor Cyan
Write-Host "AgriConnect Backend Startup" -ForegroundColor Cyan
Write-Host "=======================================" -ForegroundColor Cyan
Write-Host ""

if (Test-Path $MAVEN_BIN) {
    Write-Host "[OK] Maven found at: $MAVEN_HOME" -ForegroundColor Green
} else {
    Write-Host "[INFO] Maven not found. Downloading..." -ForegroundColor Yellow
    Write-Host ""
    
    try {
        Write-Host "Downloading Maven 3.8.1..." -ForegroundColor White
        [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
        
        $webClient = New-Object System.Net.WebClient
        $webClient.DownloadFile($MAVEN_URL, $MAVEN_ZIP)
        
        Write-Host "[OK] Download completed" -ForegroundColor Green
        Write-Host ""
        Write-Host "Extracting Maven..." -ForegroundColor White
        
        if (-not (Test-Path (Split-Path $MAVEN_HOME))) {
            New-Item -ItemType Directory -Path (Split-Path $MAVEN_HOME) | Out-Null
        }
        
        Expand-Archive -Path $MAVEN_ZIP -DestinationPath (Split-Path $MAVEN_HOME) -Force
        Remove-Item $MAVEN_ZIP -Force
        
        Write-Host "[OK] Maven ready" -ForegroundColor Green
        Write-Host ""
        
    } catch {
        Write-Host "[ERROR] Failed to setup Maven" -ForegroundColor Red
        Write-Host "Please install Maven manually from:" -ForegroundColor Yellow
        Write-Host "https://maven.apache.org/download.cgi" -ForegroundColor White
        exit 1
    }
}

$env:MAVEN_HOME = $MAVEN_HOME
$env:PATH = "$MAVEN_HOME\bin;$env:PATH"

# Set JAVA_HOME if not already set
if (-not $env:JAVA_HOME) {
    $javaPath = (Get-Command java).Source
    $javaHome = Split-Path -Parent (Split-Path -Parent $javaPath)
    $env:JAVA_HOME = $javaHome
    Write-Host "JAVA_HOME set to: $javaHome" -ForegroundColor White
}

Write-Host "Maven Ready" -ForegroundColor White
& $MAVEN_BIN --version 2>&1 | Select-Object -First 1
Write-Host ""

$backendDir = Join-Path (Get-Location) "backend"
if (-not (Test-Path $backendDir)) {
    Write-Host "[ERROR] Backend directory not found" -ForegroundColor Red
    exit 1
}

Write-Host "=======================================" -ForegroundColor Cyan
Write-Host "Starting AgriConnect Backend" -ForegroundColor Cyan
Write-Host "=======================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Location: $backendDir" -ForegroundColor White
Write-Host "URL: http://localhost:8080" -ForegroundColor Green
Write-Host "Building (2-3 min first time)..." -ForegroundColor Gray
Write-Host ""

Set-Location $backendDir
& $MAVEN_BIN spring-boot:run

