# Image Optimization Demo - Commands

## 1. BUILD & COMPARE IMAGE SIZES

# Build from 4-stage Dockerfile
docker build -f Dockerfile.4stages -t app:4stages .

# Build from 2-stage Dockerfile  
docker build -f Dockerfile.2stages -t app:2stages .

# Build from 1-stage Dockerfile
docker build -f Dockerfile.1stage -t app:1stage .

# Compare image sizes
docker images | grep app:

# Result: 1stage will be SMALLEST (most optimized)


## 2. POSTGRES WITH DATA PERSISTENCE

# Build PostgreSQL image
docker build -f Dockerfile.postgres -t mypg:v1 .

# Run container with volume (persist data)
docker run -d \
  --name pg-container-1 \
  -v pg-data:/var/lib/postgresql/data \
  mypg:v1

# Wait 5 seconds for DB to initialize
sleep 5

# Verify data exists in container
docker exec pg-container-1 psql -U admin -d myapp -c "SELECT * FROM users;"

# OUTPUT should show 3 rows inserted by init-db.sql


## 3. INSERT ADDITIONAL DATA & SAVE AS IMAGE

# Add more data to running container
docker exec pg-container-1 psql -U admin -d myapp -c \
  "INSERT INTO users (name, email) VALUES ('New User', 'newuser@example.com');"

# Verify new data exists
docker exec pg-container-1 psql -U admin -d myapp -c "SELECT * FROM users;"

# Save container state as new image
docker commit pg-container-1 mypg:with-data

# Stop original container
docker stop pg-container-1


## 4. VERIFY DATA PERSISTENCE - RUN FROM NEW IMAGE

# Run new container from saved image
docker run -d \
  --name pg-container-2 \
  -v pg-data:/var/lib/postgresql/data \
  mypg:with-data

# Wait 3 seconds
sleep 3

# Check data - should have 4 rows (3 original + 1 new)
docker exec pg-container-2 psql -U admin -d myapp -c "SELECT * FROM users;"

# Stop second container
docker stop pg-container-2

# Cleanup
docker rm pg-container-1 pg-container-2
docker volume rm pg-data
