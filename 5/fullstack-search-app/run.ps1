#!/usr/bin/env pwsh

function Show-Header {
    param([string]$Title)
    Write-Host "`n$('='*70)" -ForegroundColor Cyan
    Write-Host "  $Title" -ForegroundColor Cyan
    Write-Host "$('='*70)`n" -ForegroundColor Cyan
}

function Check-Docker {
    try {
        docker --version | Out-Null
        return $true
    } catch {
        return $false
    }
}

# Main script
Show-Header "FULL-STACK SEARCH APPLICATION - Docker Compose"

# Check Docker
if (-not (Check-Docker)) {
    Write-Host "ERROR: Docker is not installed or not running!" -ForegroundColor Red
    exit 1
}
Write-Host "SUCCESS: Docker is running" -ForegroundColor Green

# Parse arguments
if ($args[0] -eq 'down') {
    $action = 'down'
} elseif ($args[0] -eq 'logs') {
    $action = 'logs'
} elseif ($args[0] -eq 'up') {
    $action = 'up'
} else {
    $action = 'build'
}

Show-Header "DOCKER COMPOSE - $($action.ToUpper())"

switch ($action) {
    'build' {
        Write-Host "`n1. Building Docker images..." -ForegroundColor Yellow
        docker-compose build --no-cache
        
        Write-Host "`n2. Starting containers..." -ForegroundColor Yellow
        docker-compose up -d
        
        Write-Host "`n3. Initializing database..." -ForegroundColor Yellow
        Start-Sleep -Seconds 15
        
        Write-Host "`n4. Running database setup script..." -ForegroundColor Yellow
        try {
            docker exec search-db /opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P P@ssw0rd123 -i /app/init.sql
        } catch {
            Write-Host "Note: Database may already exist (this is OK)" -ForegroundColor Gray
        }
        
        Write-Host "`n5. Waiting for services to be ready..." -ForegroundColor Yellow
        
        Show-Header "SERVICES RUNNING"
        Write-Host "Frontend:  http://localhost:3000" -ForegroundColor Green
        Write-Host "Backend:   http://localhost:8080" -ForegroundColor Green
        Write-Host "Database:  localhost:1433" -ForegroundColor Green
        Write-Host "`nUsername: sa" -ForegroundColor Gray
        Write-Host "Password: P@ssw0rd123" -ForegroundColor Gray
    }
    'up' {
        docker-compose up -d
        Write-Host "Services started!" -ForegroundColor Green
    }
    'down' {
        docker-compose down
        Write-Host "Services stopped!" -ForegroundColor Green
    }
    'logs' {
        docker-compose logs -f
    }
    default {
        Write-Host "Usage: .\run.ps1 [build|up|down|logs]" -ForegroundColor Yellow
        Write-Host "  build  - Build and start all services" -ForegroundColor Gray
        Write-Host "  up     - Start existing containers" -ForegroundColor Gray
        Write-Host "  down   - Stop all containers" -ForegroundColor Gray
        Write-Host "  logs   - View container logs" -ForegroundColor Gray
    }
}

Write-Host "`n"
