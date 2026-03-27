# QUICK START - Full-Stack Search App

## 30-Second Setup

```powershell
# 1. Go to folder
cd e:\hk2nam4\Kientruc_Lab\Lab_06\5\fullstack-search-app

# 2. Build and start (ONE command)
.\run.ps1 build

# 3. Open browser
# Frontend:  http://localhost:3000
# Backend:   http://localhost:8080/api/health

# 4. Type in search box (try: "laptop", "keyboard", "cable")
```

## What You Get

✅ **Frontend** (React + Nginx)
  - Beautiful search interface
  - 300ms debounce = optimized API calls
  - Responsive product grid
  - Real-time search results

✅ **Backend** (Spring Boot)  
  - REST API on port 8080
  - Health check endpoint
  - Product search functionality
  - Connected to SQL Server

✅ **Database** (SQL Server)
  - 10 sample products pre-loaded
  - Stored procedures ready
  - Full-text search capability
  - Sample data for testing

✅ **Docker**
  - All-in-one deployment
  - Auto-start in correct order
  - Health checks enabled
  - Easy to stop/restart

## Commands

```powershell
# Build and start (FIRST TIME ONLY)
.\run.ps1 build

# Start existing containers (next times)
.\run.ps1 up

# Stop containers
.\run.ps1 down

# View live logs
.\run.ps1 logs
```

## Endpoints

```bash
# Search API
GET http://localhost:8080/api/search?keyword=laptop

# Health check
GET http://localhost:8080/api/health

# Get all products
GET http://localhost:8080/api/products

# Frontend
http://localhost:3000
```

## Database Connection (Optional)

```
Server:    localhost,1433
Username:  sa
Password:  P@ssw0rd123
Database:  SearchDB
```

## Debounce Explanation

**Normal search:** Type "laptop" = 6 API calls (l, la, lap, lapt, lapto, laptop)  
**With debounce:** Type "laptop" = 1 API call (after 300ms of no typing)

**Result:** 6x fewer API calls = Better performance!

## Architecture

```
React (3000) 
    ↓ HTTP
Spring Boot API (8080)
    ↓ JDBC
SQL Server (1433)
```

## Troubleshooting

**Port already in use?**
```powershell
# Change ports in docker-compose.yml
# Or kill process on port:
Get-Process | Where-Object {$_.ProcessName -like "*node*"} | Stop-Process
```

**Can't connect to database?**
```bash
# Wait 30 seconds and try again
# SQL Server takes time to start

# Check logs:
docker logs search-db
```

**Frontend blank?**
```bash
# Check backend is running:
curl http://localhost:8080/api/health

# Restart frontend:
docker restart search-ui
```

## Sample Search Terms

Try these in the search box:
- "laptop" → 1 result
- "keyboard" → 1 result  
- "cable" → 1 result
- "electronics" → 5 results
- "office" → 2 results
- "accessories" → 3 results
- "desk" → 1 result

## File Structure

```
fullstack-search-app/
├── frontend/          → React app with debounce
├── backend/           → Spring Boot REST API
├── database/          → SQL Server init script
├── docker-compose.yml → Orchestration
├── run.ps1            → Automation script
└── README.md          → Full documentation
```

## Next: Try modifying

1. **Change debounce delay**: Edit `frontend/src/App.js` line ~40 (300 → 500)
2. **Add new products**: Edit `database/init.sql` INSERT statements
3. **Add new API endpoint**: Edit `backend/.../SearchController.java`

---

**Ready?** Run `.\run.ps1 build` now! 🚀
