# Event-Driven Architecture Demo - Docker Runner
# Usage: .\run-demo.ps1 [choreography|orchestration|both]

param(
    [ValidateSet("choreography", "orchestration", "both")]
    [string]$Demo = "both"
)

$ScriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $ScriptPath

Write-Host "`n" -ForegroundColor Cyan
Write-Host "═" * 80 -ForegroundColor Cyan
Write-Host "🎭 EVENT-DRIVEN ARCHITECTURE - Docker Compose Demo Runner" -ForegroundColor Cyan
Write-Host "═" * 80 -ForegroundColor Cyan
Write-Host ""

function Show-Header {
    param([string]$Title, [string]$Color)
    Write-Host "`n$Title" -ForegroundColor $Color
    Write-Host ("-" * 80)
}

function Run-Demo {
    param(
        [string]$DemoName,
        [string]$ServiceName,
        [string]$Description
    )
    
    Show-Header "🎬 Running: $Description" "Yellow"
    
    docker-compose -f docker-compose.yml run --rm $ServiceName
    
    Write-Host ""
    Write-Host "✅ $DemoName Demo Completed!" -ForegroundColor Green
    Write-Host ""
}

# Check if Docker is running
Write-Host "🔍 Checking Docker..." -ForegroundColor Cyan
try {
    docker ps > $null 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ Docker is running" -ForegroundColor Green
    }
}
catch {
    Write-Host "❌ Docker is not running or not installed!" -ForegroundColor Red
    Exit 1
}

Write-Host ""

# Run demos based on parameter
switch ($Demo) {
    "choreography" {
        Run-Demo "Choreography" "event-choreography" "Event Choreography Pattern (Loosely Coupled)"
    }
    
    "orchestration" {
        Run-Demo "Orchestration" "event-orchestration" "Event Orchestration Pattern (Centralized Control)"
    }
    
    "both" {
        Show-Header "🚀 Build Phase - Building Docker Images" "Magenta"
        Write-Host "Building choreography image..." -ForegroundColor Cyan
        docker-compose -f docker-compose.yml build event-choreography
        
        Write-Host "`nBuilding orchestration image..." -ForegroundColor Cyan
        docker-compose -f docker-compose.yml build event-orchestration
        
        Write-Host "`n"
        Run-Demo "Choreography" "event-choreography" "EVENT CHOREOGRAPHY - Loosely Coupled Architecture"
        Run-Demo "Orchestration" "event-orchestration" "EVENT ORCHESTRATION - Centralized Control Architecture"
    }
}

Show-Header "📊 Summary" "Cyan"
Write-Host "Choreography:  ✅ Loose coupling, Event-driven, Scalable"
Write-Host "Orchestration: ✅ Centralized control, Clear flow, Less complex"
Write-Host ""
Write-Host "Check 'COMPARISON_AND_DECISION_GUIDE.txt' for detailed analysis" -ForegroundColor Green
Write-Host ""
Write-Host "═" * 80 -ForegroundColor Cyan
Write-Host ""
