# Event-Driven Architecture Demo - Docker Runner
# Usage: .\run-demo.ps1 [choreography|orchestration|both]

param(
    [ValidateSet("choreography", "orchestration", "both")]
    [string]$Demo = "both"
)

$ScriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $ScriptPath

Write-Host ""
Write-Host "================================================================" -ForegroundColor Cyan
Write-Host "EVENT-DRIVEN ARCHITECTURE - Docker Compose Demo Runner" -ForegroundColor Cyan
Write-Host "================================================================" -ForegroundColor Cyan
Write-Host ""

function Show-Header {
    param([string]$Title, [string]$Color)
    Write-Host ""
    Write-Host $Title -ForegroundColor $Color
    Write-Host "================================================================"
}

function Run-Demo {
    param(
        [string]$DemoName,
        [string]$ServiceName,
        [string]$Description
    )
    
    Show-Header $Description "Yellow"
    
    docker-compose -f docker-compose.yml run --rm $ServiceName
    
    Write-Host ""
    Write-Host ("SUCCESS: " + $DemoName + " Demo Completed!") -ForegroundColor Green
    Write-Host ""
}

# Check if Docker is running
Write-Host "Checking Docker..." -ForegroundColor Cyan
$dockerCheck = docker ps 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "SUCCESS: Docker is running" -ForegroundColor Green
} else {
    Write-Host "ERROR: Docker is not running!" -ForegroundColor Red
    Exit 1
}

Write-Host ""

# Run demos based on parameter
switch ($Demo) {
    "choreography" {
        Run-Demo "Choreography" "event-choreography" "EVENT CHOREOGRAPHY - Loosely Coupled, Event-Driven"
    }
    
    "orchestration" {
        Run-Demo "Orchestration" "event-orchestration" "EVENT ORCHESTRATION - Centralized Control"
    }
    
    "both" {
        Show-Header "BUILD PHASE - Building Docker Images" "Magenta"
        Write-Host "Building choreography image..." -ForegroundColor Cyan
        docker-compose -f docker-compose.yml build event-choreography
        
        Write-Host ""
        Write-Host "Building orchestration image..." -ForegroundColor Cyan
        docker-compose -f docker-compose.yml build event-orchestration
        
        Write-Host ""
        Run-Demo "Choreography" "event-choreography" "EVENT CHOREOGRAPHY - Loosely Coupled, Event-Driven"
        Run-Demo "Orchestration" "event-orchestration" "EVENT ORCHESTRATION - Centralized Control"
    }
}

Show-Header "SUMMARY" "Cyan"
Write-Host "Choreography:  SUCCESS Loose coupling, Event-driven, Scalable"
Write-Host "Orchestration: SUCCESS Centralized control, Clear flow, Less complex"
Write-Host ""
Write-Host "Check 'COMPARISON_AND_DECISION_GUIDE.txt' for detailed analysis" -ForegroundColor Green
Write-Host ""
Write-Host "================================================================" -ForegroundColor Cyan
Write-Host ""

