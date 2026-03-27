#!/usr/bin/env pwsh

# Wait for SQL Server to be ready
Write-Host "Waiting for SQL Server to be ready..." -ForegroundColor Yellow
Start-Sleep -Seconds 10

# Initialize database
Write-Host "Initializing database..." -ForegroundColor Yellow
docker exec search-db /opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P P@ssw0rd123 -i /app/init.sql

Write-Host "Database initialized!" -ForegroundColor Green
