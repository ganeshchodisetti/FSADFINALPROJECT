# AgriConnect Backend - Quick Reference

## Quick Start

### 1. Prerequisites
- Java JDK 17+
- Maven 3.8+
- MySQL 8.0+

### 2. Database Setup
```bash
mysql -u root -p
CREATE DATABASE agriconnect;
```

### 3. Configure Credentials
Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/agriconnect
spring.datasource.username=root
spring.datasource.password=root
```

### 4. Build & Run
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### 5. Verify
```bash
curl http://localhost:8080/api/health
```

---

## API Endpoints Quick List

### Users
```
POST   /api/users/register          - Register new user
POST   /api/users/login             - User login
GET    /api/users                   - Get all users
GET    /api/users/{id}              - Get user by ID
GET    /api/users/role/{role}       - Get users by role
GET    /api/users/active/all        - Get active users
PUT    /api/users/{id}              - Update user
PUT    /api/users/{id}/deactivate   - Deactivate user
DELETE /api/users/{id}              - Delete user
```

### Schemes
```
POST   /api/schemes                 - Create scheme
GET    /api/schemes                 - Get all schemes
GET    /api/schemes/{id}            - Get scheme by ID
GET    /api/schemes/active/all      - Get active schemes
GET    /api/schemes/search/{keyword} - Search schemes
PUT    /api/schemes/{id}            - Update scheme
PUT    /api/schemes/{id}/deactivate - Deactivate scheme
DELETE /api/schemes/{id}            - Delete scheme
```

### Expert Services
```
POST   /api/expert-services         - Create service
GET    /api/expert-services         - Get all services
GET    /api/expert-services/{id}    - Get service by ID
GET    /api/expert-services/expert/{id} - Get expert's services
GET    /api/expert-services/active/all - Get active services
GET    /api/expert-services/search/{keyword} - Search services
PUT    /api/expert-services/{id}    - Update service
PUT    /api/expert-services/{id}/deactivate - Deactivate service
DELETE /api/expert-services/{id}    - Delete service
```

### Public Programs
```
POST   /api/public-programs         - Create program
GET    /api/public-programs         - Get all programs
GET    /api/public-programs/{id}    - Get program by ID
GET    /api/public-programs/active/all - Get active programs
GET    /api/public-programs/search/{keyword} - Search programs
PUT    /api/public-programs/{id}    - Update program
PUT    /api/public-programs/{id}/deactivate - Deactivate program
DELETE /api/public-programs/{id}    - Delete program
```

### Contacts
```
POST   /api/contacts                - Submit contact message
GET    /api/contacts                - Get all contacts
GET    /api/contacts/{id}           - Get contact by ID
GET    /api/contacts/status/{status} - Get contacts by status
GET    /api/contacts/pending/all    - Get pending contacts
PUT    /api/contacts/{id}/reply     - Reply to contact
PUT    /api/contacts/{id}/mark-reviewed - Mark reviewed
DELETE /api/contacts/{id}           - Delete contact
```

### Health
```
GET    /api/health                  - Health check
```

---

## Database Tables

```
users
├── id (Long, PK)
├── name (String)
├── email (String, Unique)
├── password (String)
├── phone (String)
├── address (String)
├── role (Enum: FARMER, EXPERT, PUBLIC, ADMIN)
├── profileImage (String)
├── isActive (Boolean)
├── createdAt (DateTime)
└── updatedAt (DateTime)

schemes
├── id (Long, PK)
├── title (String)
├── description (String)
├── image (String, LONGTEXT)
├── details (String, LONGTEXT)
├── eligibility (String, LONGTEXT)
├── benefits (String, LONGTEXT)
├── applicationProcess (String, LONGTEXT)
├── isActive (Boolean)
├── createdAt (DateTime)
└── updatedAt (DateTime)

expert_service
├── id (Long, PK)
├── expert_id (FK to users)
├── title (String)
├── description (String)
├── image (String, LONGTEXT)
├── details (String, LONGTEXT)
├── price (Double)
├── duration (String)
├── isActive (Boolean)
├── createdAt (DateTime)
└── updatedAt (DateTime)

public_program
├── id (Long, PK)
├── title (String)
├── description (String)
├── image (String, LONGTEXT)
├── details (String, LONGTEXT)
├── location (String)
├── date (String)
├── organizer (String)
├── isActive (Boolean)
├── createdAt (DateTime)
└── updatedAt (DateTime)

contact
├── id (Long, PK)
├── name (String)
├── email (String)
├── subject (String)
├── message (String, LONGTEXT)
├── adminReply (String, LONGTEXT)
├── status (Enum: PENDING, REVIEWED, REPLIED, CLOSED)
├── createdAt (DateTime)
└── updatedAt (DateTime)
```

---

## File Structure

```
backend/
├── src/main/java/com/agriconnect/agriconnect_backend/
│   ├── AgriConnectBackendApplication.java
│   ├── config/
│   │   └── CorsConfig.java
│   ├── controller/
│   │   ├── UserController.java
│   │   ├── SchemeController.java
│   │   ├── ExpertServiceController.java
│   │   ├── PublicProgramController.java
│   │   ├── ContactController.java
│   │   └── HealthController.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── Scheme.java
│   │   ├── ExpertService.java
│   │   ├── PublicProgram.java
│   │   └── Contact.java
│   ├── dto/
│   │   ├── UserDTO.java
│   │   ├── SchemeDTO.java
│   │   ├── ExpertServiceDTO.java
│   │   ├── PublicProgramDTO.java
│   │   ├── ContactDTO.java
│   │   ├── LoginRequest.java
│   │   ├── LoginResponse.java
│   │   ├── RegisterRequest.java
│   │   └── ApiResponse.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── SchemeRepository.java
│   │   ├── ExpertServiceRepository.java
│   │   ├── PublicProgramRepository.java
│   │   └── ContactRepository.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── SchemeService.java
│   │   ├── ExpertServiceImpl.java
│   │   ├── PublicProgramService.java
│   │   └── ContactService.java
│   └── exception/
│       ├── ResourceNotFoundException.java
│       ├── InvalidCredentialsException.java
│       ├── UserAlreadyExistsException.java
│       └── GlobalExceptionHandler.java
└── src/main/resources/
    └── application.properties
```

---

## Common Curl Commands

### Register User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Farmer",
    "email": "john@email.com",
    "password": "password123",
    "phone": "+91-9999999999",
    "address": "Village Name",
    "role": "FARMER"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@email.com",
    "password": "password123"
  }'
```

### Get All Schemes
```bash
curl http://localhost:8080/api/schemes
```

### Search Schemes
```bash
curl http://localhost:8080/api/schemes/search/PM-KISAN
```

### Submit Contact
```bash
curl -X POST http://localhost:8080/api/contacts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "User Name",
    "email": "user@email.com",
    "subject": "Query",
    "message": "I have a question..."
  }'
```

### Health Check
```bash
curl http://localhost:8080/api/health
```

---

## Useful Spring Boot Commands

### Clean Build
```bash
mvn clean
```

### Compile
```bash
mvn compile
```

### Run Tests
```bash
mvn test
```

### Build JAR
```bash
mvn package
```

### Run Application
```bash
mvn spring-boot:run
```

### View Dependencies
```bash
mvn dependency:tree
```

---

## Key Technologies

- **Spring Boot 3.2.0** - Framework
- **Spring Data JPA** - ORM
- **Hibernate** - JPA Provider
- **MySQL 8.0** - Database
- **Lombok** - Reduce Boilerplate
- **Jakarta Validation** - Validation
- **Maven** - Build Tool

---

## Default Credentials

```
Database:
  Host: localhost:3306
  Username: root
  Password: root
  Database: agriconnect

Server:
  Port: 8080
  Context Path: /
```

---

## Troubleshooting Quick Tips

| Issue | Solution |
|-------|----------|
| Port 8080 in use | Change `server.port` in `application.properties` |
| Database not found | Run `CREATE DATABASE agriconnect;` |
| Build fails | Run `mvn clean install -DskipTests` |
| Connection timeout | Verify MySQL is running |
| CORS errors | Check `CorsConfig.java` |

---

## Next Steps

1. Initialize sample data
2. Deploy to cloud (AWS, Azure, etc.)
3. Implement JWT authentication
4. Add API documentation with Swagger
5. Set up CI/CD pipeline
6. Add comprehensive logging

---
