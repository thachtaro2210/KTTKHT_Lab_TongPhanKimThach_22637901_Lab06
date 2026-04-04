# KTTKHT Lab - Tông Phan Kim Thạch (22637901) - Lab 06

Comprehensive collection of microservices and database architecture demonstrations showcasing modern application patterns and best practices.

## 📋 Project Overview

This lab covers advanced topics in software architecture including:
- **Docker & Containerization** - Image optimization and multi-stage builds
- **Database Partitioning** - Horizontal, vertical, and function-based partitioning strategies
- **Microservices Architecture** - Service-based systems with async communication
- **Event-Driven Patterns** - Event Choreography vs Event Orchestration
- **Full-Stack Applications** - End-to-end deployment with frontend, backend, and database

---

## 🏗️ Project Structure

### Lab 1: Docker Image Optimization
**Location:** `1/`

Demonstrates Docker best practices including multi-stage builds for minimal image sizes.

**Key Files:**
- `Dockerfile.1stage` - Single stage build (largest)
- `Dockerfile.2stages` - Two-stage build (medium)
- `Dockerfile.4stages` - Four-stage build (optimized, smallest)
- `Dockerfile.postgres` - PostgreSQL database image
- `app.js` - Node.js application
- `package.json` - Dependencies

**Key Results:**
- 1-stage: 47.3MB
- 2-stages: 45.6MB
- 4-stages: 396MB (optimized)

**How to Run:**
```bash
cd 1
docker build -f Dockerfile.4stages -t app:optimized .
docker run -p 3000:3000 app:optimized
```

---

### Lab 2: Database Partitioning
**Location:** `2/`

Java Spring Boot application demonstrating three database partitioning techniques.

**Partitioning Types:**
1. **Horizontal Partitioning** - Split users by gender (users_male, users_female)
2. **Vertical Partitioning** - Split columns (users_profile, users_detail)
3. **Function-based Partitioning** - Partition by user status (active, inactive, suspended)

**Technology Stack:**
- Java with Spring Boot
- PostgreSQL Database
- H2 In-Memory Database for testing
- Maven build tool

**Key Components:**
- `src/main/java/com/partition/Application.java` - Main Spring Boot app
- `src/main/java/com/partition/controller/PartitioningController.java` - REST endpoints
- `src/main/java/com/partition/entity/` - JPA entities for each partition
- `*.sql` files - DB partition setup scripts

**How to Build & Run:**
```bash
cd 2
mvn clean package
docker-compose up -d
mvn spring-boot:run
# Access: http://localhost:8080
```

---

### Lab 3: Microservices Food Delivery System
**Location:** `3/`

Service-based architecture demonstrating loosely coupled microservices with event bus communication.

**Services:**
1. **Order Service** (Port 8081) - Creates and manages food orders
2. **Payment Service** (Port 8082) - Processes payments
3. **Delivery Service** (Port 8083) - Assigns and tracks deliveries
4. **Frontend** (Port 3000) - React UI for placing orders

**Architecture Highlights:**
- Each service has its own H2 In-Memory database
- Asynchronous communication via message broker (Kafka/RabbitMQ)
- API Gateway for routing requests
- Load balancing across service replicas

**How to Build & Run:**
```bash
cd 3
docker-compose up -d
# Services automatically orchestrate via event bus
# Frontend: http://localhost:3000
```

---

### Lab 4: Event-Driven Patterns Comparison
**Location:** `4/`

Contrasts two event-driven architectural patterns:

#### Event Choreography (Loosely Coupled)
**Location:** `4/choreography/`
- Services are independent and decoupled
- Each service listens to events from EventBus
- No central orchestrator needed
- **Pros:** Scalable, resilient, flexible
- **Cons:** Complex debugging, hard to track workflow

#### Event Orchestration (Centralized Control)
**Location:** `4/orchestration/`
- Central Orchestrator controls workflow
- Synchronous request/response between services
- **Pros:** Clear control flow, easy debugging
- **Cons:** Single point of failure, scalability challenges

**How to Run:**
```bash
cd 4
docker-compose up -d
# Demo script shows real-time event processing
./run-demo.ps1
```

---

### Lab 5: Full-Stack Search Application
**Location:** `5/fullstack-search-app/`

Complete end-to-end application with search functionality across multiple components.

**Components:**
1. **Frontend** (React)
   - `src/App.js` - Main React component
   - `public/index.html` - Entry point
   - Nginx reverse proxy

2. **Backend** (Java Spring Boot)
   - REST API for search operations
   - Business logic layer
   - Data access layer

3. **Database** (PostgreSQL)
   - Schema initialization
   - Sample data seeding

**Key Features:**
- Containerized deployment
- Database volume persistence
- Health checks
- Environment-based configuration

**How to Run:**
```bash
cd 5/fullstack-search-app
docker-compose up -d
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080
# Initialize DB: ./init-db.ps1
```

---

## 🛠️ Technologies Used

| Technology | Purpose | Version |
|-----------|---------|---------|
| Docker | Containerization | Latest |
| Java | Backend services | 11+ |
| Spring Boot | Framework | 2.x+ |
| React | Frontend UI | 16+ |
| PostgreSQL | Relational database | 12+ |
| Maven | Build tool | 3.6+ |
| Node.js | Lab 1 app runtime | 14+ |
| Kafka/RabbitMQ | Message broker | Latest |

---

## 📊 Key Concepts Demonstrated

### Database Partitioning
- Reduces table size for better performance
- Improves query speed on specific partitions
- Enables parallel processing
- Three strategies: horizontal, vertical, function-based

### Microservices
- Service independence
- Technology diversity
- Horizontal scaling
- Fault isolation

### Event-Driven Architecture
- Asynchronous communication
- Loose coupling between services
- Event sourcing patterns
- Message-driven workflows

### Docker Best Practices
- Multi-stage builds for size optimization
- Layer caching efficiency
- Security scanning
- Volume management

---

## 🚀 Quick Start

### Prerequisites
- Docker & Docker Compose
- Java 11+ (for backend services)
- Node.js 14+ (for frontend)
- Maven 3.6+
- PowerShell (for running demo scripts)

### Running All Labs
```bash
# Lab 1 - Docker optimization
cd 1 && docker build -f Dockerfile.4stages -t app:optimized . && docker run -p 3000:3000 app:optimized

# Lab 2 - Database partitioning
cd ../2 && docker-compose up -d && mvn spring-boot:run

# Lab 3 - Microservices
cd ../3 && docker-compose up -d

# Lab 4 - Event patterns
cd ../4 && docker-compose up -d && ./run-demo.ps1

# Lab 5 - Full stack
cd ../5/fullstack-search-app && docker-compose up -d
```

---

## 📝 Notes

- Each lab is **independent** and can be run separately
- Docker Compose files handle service orchestration
- Sample data is auto-populated on startup
- All services include health checks
- Logs are available via Docker Desktop or terminal

---

## 👥 Contributors

- **Primary Developer:** Tông Phan Kim Thạch (22637901)
- **Architecture & Design:** thachtaro2210
- **Testing & Documentation:** Team collaboration

---

## 📄 License

Educational project for learning purposes.

---

**Last Updated:** April 2026
