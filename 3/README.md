# Online Food Delivery - Service-Based Architecture

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────┐
│                   React Frontend (Port 3000)            │
│              📱 Beautiful, Responsive UI                │
└────────────────┬────────────────────────────────────────┘
                 │
    ┌────────────┼────────────┐
    │            │            │
    ▼            ▼            ▼
┌─────────┐ ┌──────────┐ ┌───────────┐
│ Order   │ │ Payment  │ │ Delivery  │
│ Service │ │ Service  │ │ Service   │
│(8081)   │ │(8082)    │ │(8083)     │
└────┬────┘ └────┬─────┘ └────┬──────┘
     └───────────┼────────────┘
                 │
                 ▼
         ┌──────────────────┐
         │  MySQL Database  │
         │   (Shared DB)    │
         └──────────────────┘
```

## 🚀 Quick Start

### Cách 1: Docker Compose (Dễ nhất)
```bash
cd e:\hk2nam4\Kientruc_Lab\Lab_06\3

# Build + Run tất cả services
docker-compose up --build

# Output:
# ✅ MySQL running on port 3306
# ✅ Order Service on port 8081
# ✅ Payment Service on port 8082
# ✅ Delivery Service on port 8083
# ✅ Frontend on port 3000
```

### Cách 2: Mở browser
```
http://localhost:3000
```

## 📱 Frontend Features

- **Orders Tab**: Xem tất cả đơn hàng từ Order Service
- **Payments Tab**: Xem transactions từ Payment Service
- **Deliveries Tab**: Xem delivery tracking từ Delivery Service
- **Real-time Updates**: Fetch dữ liệu từ 3 services
- **Responsive Design**: Mobile-friendly UI

## 🔧 Services Overview

| Service | Port | Database | Endpoint |
|---------|------|----------|----------|
| Order | 8081 | MySQL | /api/orders |
| Payment | 8082 | MySQL | /api/payments |
| Delivery | 8083 | MySQL | /api/deliveries |
| Frontend | 3000 | N/A | http://localhost:3000 |

## 📡 API Endpoints

### Order Service (Port 8081)
```
GET    /api/orders           - Get all orders
POST   /api/orders           - Create new order
GET    /api/orders/{id}      - Get order by ID
PUT    /api/orders/{id}/status - Update order status
```

### Payment Service (Port 8082)
```
GET    /api/payments         - Get all payments
POST   /api/payments         - Process payment
GET    /api/payments/{id}    - Get payment by ID
POST   /api/payments/{id}/refund - Refund payment
```

### Delivery Service (Port 8083)
```
GET    /api/deliveries       - Get all deliveries
POST   /api/deliveries       - Assign delivery
GET    /api/deliveries/{id}  - Get delivery by ID
PUT    /api/deliveries/{id}/status - Update delivery status
```

## 🗂️ Project Structure

```
3/
├── docker-compose.yml              # Master orchestration
├── order-service/                  # Service 1: Order Management
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
├── payment-service/                # Service 2: Payment Processing
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
├── delivery-service/               # Service 3: Delivery Tracking
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
└── frontend/                       # React UI
    ├── package.json
    ├── Dockerfile
    └── src/
        ├── App.js
        ├── App.css
        └── index.js
```

## ✨ Code Quality

✅ **Clean Architecture**
- Separation of concerns (Entity, Repository, Service, Controller)
- Single Responsibility Principle
- DRY (Don't Repeat Yourself)

✅ **Spring Boot Best Practices**
- Dependency Injection
- JPA/Hibernate ORM
- RESTful API design
- Cross-Origin Resource Sharing (CORS)

✅ **Modern Frontend**
- React Hooks (useState, useEffect)
- Axios for API calls
- Beautiful CSS Grid layout
- Responsive design

✅ **Docker & DevOps**
- Multi-stage builds (faster images)
- Service orchestration
- Health checks
- Volume management

## 🎯 Key Learning Points

1. **Microservices Architecture**: 3 independent services with own databases
2. **Service Communication**: Frontend calls multiple services
3. **Database Normalization**: Shared MySQL instance
4. **Scalability**: Each service can scale independently
5. **Resilience**: Services are loosely coupled

## 📸 Screenshot Checklist

- ✅ Frontend homepage
- ✅ Orders tab (showing 3 restaurants)
- ✅ Payments tab (showing payment details)
- ✅ Deliveries tab (showing driver info)
- ✅ API responses (JSON data)

## 🛠️ Troubleshooting

### Port already in use?
```bash
# Kill process on port 3000
lsof -ti:3000 | xargs kill -9

# Kill process on port 8081-8083
lsof -ti:8081 | xargs kill -9
```

### MySQL connection failed?
```bash
# Wait a bit for MySQL to start (10-15 seconds)
# Or check Docker logs
docker-compose logs mysql
```

### Frontend can't reach backend?
- Make sure all services are running: `docker-compose ps`
- Check API URLs in App.js (should match service ports)
- Check CORS headers in controllers (@CrossOrigin)

## 🎉 Next Steps

1. Run: `docker-compose up --build`
2. Wait 30 seconds for all services to start
3. Open browser: `http://localhost:3000`
4. Explore 3 tabs
5. Take screenshots!
