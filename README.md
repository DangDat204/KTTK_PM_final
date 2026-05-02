# 🚗 License Plate Recognition Model Management System

A complete full-stack application for managing license plate recognition AI models with a Spring Boot backend, React frontend, Docker deployment, and MySQL database.

## 🎯 Project Overview

This is a comprehensive mock AI training & recognition system that explores:
- ✅ Model lifecycle management (create, train, version)
- ✅ Training simulation with realistic data generation
- ✅ Dataset management and mapping
- ✅ Recognition result tracking with violation classification
- ✅ React-based web UI for all operations
- ✅ Docker containerization with persistent database

**IMPORTANT**: This project follows strict architectural principles:
- **Backend**: No DTOs - Entities used directly in request/response
- **Jackson Annotations** - @JsonIgnore prevents infinite recursion
- **Clean Architecture** - Controller → Service → Repository → Entity
- **Frontend**: Component-based React with Hooks
- **Deployment**: Docker Compose with MySQL persistence

---

## 🛠️ Tech Stack

### Backend
| Component | Version | Purpose |
|-----------|---------|---------|
| **Java** | 17+ | Programming language |
| **Spring Boot** | 3.2.4 | Application framework |
| **Spring Data JPA** | 3.2.4 | ORM framework |
| **Hibernate** | 6.4 | JPA implementation |
| **MySQL** | 8.0+ | Database |
| **Lombok** | Latest | Code generation |
| **Maven** | 3.6+ | Build tool |

### Frontend
| Component | Version | Purpose |
|-----------|---------|---------|
| **React** | 18.2.0 | UI library |
| **React Router** | 6.20.0 | Client-side routing |
| **Axios** | 1.6.0 | HTTP client |
| **Node.js** | 16+ | Runtime |
| **npm** | 8+ | Package manager |

### Deployment
| Component | Purpose |
|-----------|---------|
| **Docker** | Containerization |
| **Docker Compose** | Multi-container orchestration |
| **Persistent Volumes** | Database persistence |

---

## 📋 Prerequisites

- **Java 17 or higher** - [Download](https://www.oracle.com/java/technologies/downloads/)
- **Node.js 16+ with npm** - [Download](https://nodejs.org/)
- **MySQL 8.0+** - [Download](https://dev.mysql.com/downloads/mysql/)
- **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
- **Docker & Docker Compose** - [Download](https://www.docker.com/products/docker-desktop)
- **Git** - [Download](https://git-scm.com/downloads)

---

## 🚀 Quick Start (Docker Recommended)

### Option A: Using Docker (Complete Stack)

```bash
# 1. Navigate to project directory
cd CodeKTTK

# 2. Start MySQL database with Docker
docker compose up -d

# 3. Build and run backend (auto-connects to Docker MySQL)
cd backend
mvn clean install
mvn spring-boot:run

# Backend will be available at: http://localhost:8080/api

# 4. In a new terminal, start frontend
cd ../frontend
npm install
npm start

# Frontend will be available at: http://localhost:3000
```

### Option B: Manual Setup (Local MySQL)

**Backend Setup:**
```bash
# 1. Ensure MySQL is running on localhost:3306
# 2. Create database
mysql -u root -p
CREATE DATABASE lprms_db;

# 3. Update application.yml with credentials
# 4. Build and run
cd backend
mvn clean install
mvn spring-boot:run
```

**Frontend Setup:**
```bash
# 5. In new terminal, setup frontend
cd frontend
npm install
cp .env.example .env.local
npm start
```

### Option C: Clone or Setup Project

```bash
# Navigate to project directory
cd CodeKTTK
```

### Quick Start with Docker
```bash
# Start all services (MySQL + Backend auto-starts)
docker compose up -d

# Check services
docker compose ps

# View backend logs
docker compose logs -f backend

# Stop services
docker compose down
```

---

## � Frontend Features

### React Components

#### 🏠 Home (Dashboard)
- System statistics overview (models, datasets, recognitions)
- Feature cards describing each module
- Backend API connection status indicator

#### 🤖 Model Management
- Grid view of all AI models
- Show model status (TRAINED/NOT_TRAINED)
- Display accuracy and version information
- Create new models with name, architecture, version
- Edit/update model details
- Delete models

#### 📁 Dataset Management
- Table view of license plate datasets
- Show license plate number, description, image file
- Create new datasets
- Edit dataset information
- Delete datasets

#### 🏋️ Training Management
- Select target model for training
- Multi-select datasets to use in training
- Configure training parameters:
  - Batch size
  - Number of epochs
  - Early stopping flag
- Start training simulation (2-second mock)
- Display training results:
  - Accuracy (80-98%)
  - Loss Start/End metrics
  - Precision score
- Training history table
- Save model version

#### 🔍 Recognition Management
- Select trained model (filters to TRAINED status only)
- Perform recognition simulation
- View recognition results:
  - License plate number
  - Verification status (VERIFIED/UNVERIFIED)
  - Associated violation type
  - Penalty/fine amount
- Recognition history with grid display

#### ⚖️ Violation Management
- Card-based view of all violation types
- Show violation name, penalty amount, description
- Create new violation types
- Delete violation types

### UI/UX Features
- ✅ Responsive design (mobile, tablet, desktop)
- ✅ Purple/blue gradient theme (#667eea - #764ba2)
- ✅ Loading states for all async operations
- ✅ Error handling with user-friendly alerts
- ✅ Navigation menu with active route highlighting
- ✅ Form validation and feedback

---

## �📊 Database Schema

### Entity Relationships

```
Model (1) ──── (Many) TrainingConfig ──── (1) TrainingResult
      │              │
      │              └── (Many) TrainingDatasetMapping
      │                         │
      │                         └── (Many) Dataset
      │
      └── (Many) RecognitionResult ──── ViolationType
                        │
                        └── Dataset
```

### Tables

| Table | Description |
|-------|-------------|
| `tblMoHinh` | AI Models (YOLOv8, etc.) |
| `tblThongSoTrain` | Training configurations |
| `tblKQTrain` | Training results/metrics |
| `tblDataSet` | License plate images |
| `tblTrainingDatasetMapping` | Many-to-many mapping |
| `tblLoaiViPham` | Violation types |
| `tblKetQuaXacNhan` | Recognition results |

---

## 🔌 API Endpoints

### Base URL
```
http://localhost:8080/api
```

### Model Management
```
GET    /models              - Get all models
GET    /models/{id}         - Get model by ID
POST   /models              - Create model
PUT    /models/{id}         - Update model
DELETE /models/{id}         - Delete model
```

### Dataset Management
```
GET    /datasets            - Get all datasets
POST   /datasets            - Create dataset
PUT    /datasets/{id}       - Update dataset
DELETE /datasets/{id}       - Delete dataset
```

### Violation Types
```
GET    /violation-types     - Get all violation types
POST   /violation-types     - Create violation type
PUT    /violation-types/{id} - Update violation type
DELETE /violation-types/{id} - Delete violation type
```

### Training Simulation
```
POST   /training/start                 - Start mock training
GET    /training/history/{modelId}     - Get training history
POST   /training/save/{trainingResultId} - Save model version
```

### Recognition
```
POST   /training/recognition                  - Perform mock recognition
GET    /recognition-results                   - Get all results
GET    /recognition-results/by-model/{modelId} - Get results by model
```

---

## 📝 Example Requests

### Create Model
```bash
curl -X POST http://localhost:8080/api/models \
  -H "Content-Type: application/json" \
  -d '{
    "tenMoHinh": "YOLOv8 License Plate Detector",
    "kienTruc": "YOLOv8 Deep Learning",
    "phienBan": "1.0"
  }'
```

### Create Dataset
```bash
curl -X POST http://localhost:8080/api/datasets \
  -H "Content-Type: application/json" \
  -d '{
    "bienSo": "30A12345",
    "moTa": "Sample license plate image",
    "imageFile": "/images/plate1.jpg"
  }'
```

### Start Training
```bash
curl -X POST http://localhost:8080/api/training/start \
  -H "Content-Type: application/json" \
  -d '{
    "modelId": 1,
    "datasetIds": [1, 2, 3],
    "batchSize": 32,
    "epochs": 50
  }'
```

### Perform Recognition
```bash
curl -X POST http://localhost:8080/api/training/recognition \
  -H "Content-Type: application/json" \
  -d '{"modelId": 1}'
```

See [SAMPLE_REQUESTS.md](./SAMPLE_REQUESTS.md) for complete examples.

---

## 🏗️ Project Structure

```
CodeKTTK/
├── backend/                             # Java Spring Boot
│   ├── src/
│   │   └── main/java/com/lprms/
│   │       ├── entity/                  # JPA Entities
│   │       ├── repository/              # Data access layer
│   │       ├── service/                 # Business logic
│   │       └── controller/              # REST endpoints
│   ├── pom.xml
│   └── application.yml
│
├── frontend/                            # React Application
│   ├── public/
│   │   └── index.html
│   ├── src/
│   │   ├── components/
│   │   │   ├── Home.js
│   │   │   ├── ModelManagement.js
│   │   │   ├── DatasetManagement.js
│   │   │   ├── TrainingManagement.js
│   │   │   ├── RecognitionManagement.js
│   │   │   ├── ViolationManagement.js
│   │   │   └── *.css
│   │   ├── services/
│   │   │   └── api.js
│   │   ├── App.js
│   │   ├── App.css
│   │   ├── index.js
│   │   └── index.css
│   ├── package.json
│   ├── .env.example
│   └── README.md
│
├── docker-compose.yml                   # Docker configuration
├── README.md                            # This file
└── .gitignore
```

---

## 🧠 Core Logic

### Training Simulation
```
1. Create TrainingConfig (status = RUNNING)
2. Create dataset mappings
3. Sleep 2 seconds (simulate training)
4. Generate random metrics:
   - accuracy: 80-98%
   - lossStart: 0.5-1.0
   - lossEnd: 0.1-0.3
   - precision: 85-99%
5. Save TrainingResult
6. Update Model: doChinhXac & trangThai = TRAINED
7. Update TrainingConfig: trangThai = DONE
```

### Version Management
```
Increment version format: X.Y → X.(Y+1)
Example: 1.0 → 1.1
After saving model from training result
```

### Mock Recognition
```
1. Get model by ID
2. Randomly select dataset from database
3. Randomly select violation type from database
4. Generate random certification status
5. Save RecognitionResult with all associations
```

---

## 🔑 Key Design Patterns

### No DTO Pattern
✅ Entities used directly in controllers
```java
@PostMapping
public ResponseEntity<Model> createModel(@RequestBody Model model)
```

### Jackson Infinite Recursion Prevention
✅ @JsonIgnore on back-references
```java
@OneToMany(mappedBy = "model")
@JsonIgnore
private List<TrainingConfig> configs;
```

### Lazy Loading Strategy
✅ FetchType.LAZY for performance
```java
@ManyToOne(fetch = FetchType.LAZY)
private Model model;
```

### Service Layer Pattern
✅ Dependency injection via constructor
```java
@Service
@RequiredArgsConstructor
public class ModelService {
    private final ModelRepository repo;
}
```

---

## 🧪 Testing the API

### Using cURL
```bash
# Get all models
curl http://localhost:8080/api/models

# Create model
curl -X POST http://localhost:8080/api/models \
  -H "Content-Type: application/json" \
  -d '{"tenMoHinh":"Test Model"}'
```

### Using Postman
1. Import the collection from SAMPLE_REQUESTS.md
2. Set base URL: `http://localhost:8080/api`
3. Test each endpoint in sequence

### Using VS Code REST Client
Create file `test.http`:
```http
### Get all models
GET http://localhost:8080/api/models

### Create model
POST http://localhost:8080/api/models
Content-Type: application/json

{
  "tenMoHinh": "YOLOv8",
  "kienTruc": "Deep Learning"
}
```

---

## ⚙️ Configuration

### Docker Compose (docker-compose.yml)
```yaml
services:
  mysql:
    image: mysql:8.0
    ports:
      - "3306:3306"
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: lprms_db
    volumes:
      - mysql_data:/var/lib/mysql

volumes:
  mysql_data:
    driver: local
```

**Key Features:**
- ✅ Persistent storage with named volumes
- ✅ Auto-initialization with init.sql
- ✅ Port mapping for local access

### Backend Configuration (application.yml)
```yaml
spring:
  datasource:
    url: jdbc:mysql://mysql:3306/lprms_db  # Docker MySQL
    username: root
    password: root
  jpa:
    hibernate:
      ddl-auto: create-drop
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect

server:
  port: 8080
  servlet:
    context-path: /api
```

### Frontend Configuration (.env.local)
```
REACT_APP_API_URL=http://localhost:8080/api
```

For production:
```
REACT_APP_API_URL=https://your-api-domain.com/api
```

---

## � Docker Commands

### Start Services
```bash
# Start all services (MySQL + Backend)
docker compose up -d

# Check running containers
docker compose ps

# View container logs
docker compose logs -f mysql
docker compose logs -f backend
```

### Stop & Cleanup
```bash
# Stop services (preserves data)
docker compose down

# Stop and remove volumes (WARNING: deletes database!)
docker compose down -v
```

### Database Backup/Restore
```bash
# Backup database
docker compose exec mysql mysqldump -u root -proot lprms_db > backup.sql

# Restore database
docker compose exec -T mysql mysql -u root -proot lprms_db < backup.sql
```

### Verify Data Persistence
```bash
# Data persists in: docker volume ls | grep mysql_data
# Connection test: mysql -h localhost -u root -proot -D lprms_db -e "SHOW TABLES;"
```

---

## �🐛 Troubleshooting

### Issue: "Connection refused to MySQL"
```
Solution: Ensure MySQL is running on localhost:3306
Check: mysql -u root -p
```

### Issue: "Column name is reserved keyword"
```
Solution: Use backticks or configure Hibernate dialect
```

### Issue: "Circular dependency in JSON serialization"
```
Solution: Use @JsonIgnore on back-references (already done)
```

### Issue: "Port 8080 already in use"
```
Solution: Change port in application.yml
server.port: 8081
```

### Frontend Issues

**Port 3000 already in use:**
```bash
npm start -- --port 3001
```

**API connection refused:**
- Verify backend is running on `http://localhost:8080/api`
- Check `.env.local` for correct API URL
- Inspect browser console for CORS errors

### Docker Troubleshooting

**Containers won't start:**
```bash
docker compose logs
docker compose up -d --build
```

**Data lost after restart:**
- Use `docker compose down` (not `docker compose stop`)
- Data persists in named volume: `mysql_data`

---

## 📈 Performance Considerations

- ✅ Lazy loading prevents N+1 queries
- ✅ @JsonIgnore avoids unnecessary JSON serialization
- ✅ Indexes on foreign keys (auto-created by JPA)
- ✅ Connection pooling via Spring Boot default (HikariCP)

### Optimization Tips
```yaml
# In application.yml
spring:
  jpa:
    properties:
      hibernate:
        jdbc:
          batch_size: 20
          fetch_size: 50
```

---

## 🔐 Security Considerations

Current implementation is unsecured for development. Add for production:

- ✅ JWT/OAuth2 Authentication
- ✅ Request validation (@Valid, @NotNull)
- ✅ SQL injection protection (using JPA)
- ✅ CORS configuration
- ✅ Rate limiting
- ✅ HTTPS/SSL

---

## 📚 References

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Hibernate Documentation](https://hibernate.org/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Lombok Documentation](https://projectlombok.org/)
- [Jackson Documentation](https://github.com/FasterXML/jackson)

---

## 📝 License

This project is for educational purposes.

---

## 👤 Author

**Senior Java Spring Boot Architect**
- Expertise: Enterprise Java, Spring Ecosystem, Microservices
- Focus: Clean Architecture, Design Patterns, Best Practices

---

## 🚀 Next Steps

### Backend Enhancements
- [ ] Add Spring Security (JWT Authentication)
- [ ] Add Swagger/OpenAPI documentation
- [ ] Implement Redis caching
- [ ] Add audit logging (Spring Data Envers)
- [ ] Database migration (Liquibase/Flyway)
- [ ] Unit and integration tests

### Frontend Enhancements
- [ ] Add dark mode toggle
- [ ] Implement pagination for large datasets
- [ ] Add export to CSV/Excel functionality
- [ ] Add real-time WebSocket updates
- [ ] Add charting library for analytics

### DevOps & Deployment
- [ ] Docker containerization
- [ ] Kubernetes deployment manifests
- [ ] CI/CD pipeline (GitHub Actions)
- [ ] Monitoring (Spring Actuator, Prometheus)
- [ ] Load balancing with Nginx

### Feature Enhancements
- [ ] Real AI model integration (TensorFlow/PyTorch)
- [ ] S3/Cloud storage for images
- [ ] Email notifications
- [ ] Role-based access control (RBAC)
- [ ] Multi-language support (i18n)

---

## 🌐 Accessing the Application

Once all services are running, access:

| Service | URL | Purpose |
|---------|-----|---------|
| **Frontend** | http://localhost:3000 | React web application |
| **Backend API** | http://localhost:8080/api | REST API endpoints |
| **MySQL** | localhost:3306 | Database server |
| **MySQL CLI** | `docker compose exec mysql mysql -u root -proot` | Database CLI |

### First Time Setup
1. Navigate to http://localhost:3000
2. Dashboard loads with 0 models, datasets, etc.
3. Click "Models" to create your first model
4. Click "Datasets" to add license plate data
5. Click "Training" to simulate training
6. Click "Recognition" to see mock results

---

## ❓ FAQ

**Q: Why no DTO?**
A: DTOs add complexity and mapping overhead. Entities are simpler for mock systems.

**Q: How to handle circular references?**
A: Use @JsonIgnore on back-references and configure FetchType.LAZY.

**Q: Is this production-ready?**
A: No, this is for learning/demonstration. Add authentication, validation, error handling for production.

**Q: Where is the real AI training?**
A: This is a simulation. Real training would integrate TensorFlow, PyTorch, or OpenCV.

---

## 📞 Support

For issues or questions:
1. Check SAMPLE_REQUESTS.md for API examples
2. Review API_DOCUMENTATION.md for detailed endpoints
3. Check entity relationships in database schema
4. Enable SQL logging: `spring.jpa.show-sql: true`

---

**Happy Coding! 🎉**
