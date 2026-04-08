# AgriConnect Backend - Project Summary

## Project Overview

**AgriConnect** is a comprehensive agricultural platform backend built with Java Spring Boot. It provides RESTful APIs for farmers, agricultural experts, and administrators to manage schemes, services, and public programs.

## Project Goals

1. **Help Farmers:** Access government schemes and expert services
2. **Support Experts:** Offer specialized agricultural services
3. **Promote Awareness:** Share public agricultural programs and initiatives
4. **Simplify Communication:** Provide contact and feedback mechanisms
5. **Centralize Management:** Admin panel for managing all resources

## Key Features

### 1. User Management
- User registration with role-based access control (FARMER, EXPERT, PUBLIC, ADMIN)
- Secure login mechanism
- User profile management
- Account activation/deactivation
- User filtering by roles

### 2. Agricultural Schemes
- Maintain government schemes and programs
- Search and filter schemes
- Detailed eligibility and benefits information
- Application guidance

### 3. Expert Services
- Register agricultural experts and their services
- Service pricing and descriptions
- Expert filtering and search
- Service-expert relationship management

### 4. Public Programs
- Organize awareness programs and farm visits
- Location and date tracking
- Event descriptions and organizer information
- Public search and discovery

### 5. Contact Management
- User inquiry submission
- Admin response tracking
- Status management (PENDING, REVIEWED, REPLIED, CLOSED)
- Inquiry history

### 6. API Health Monitoring
- Server status checking
- Health endpoint for uptime monitoring

## Architecture

### Layered Architecture
```
┌─────────────────────────────────┐
│    REST Controllers (6)         │  - Request handling
├─────────────────────────────────┤
│    Service Layer (5)            │  - Business logic
├─────────────────────────────────┤
│    Repository Layer (5)         │  - Data access
├─────────────────────────────────┤
│    Entity Layer (5)             │  - Data models
├─────────────────────────────────┤
│    Database (MySQL)             │  - Persistence
└─────────────────────────────────┘

    Config & Exception Handling
```

### Database Schema

```
Users (Role-based)
  ├─ Farmers (Small landholding)
  ├─ Experts (Service providers)
  ├─ Public (General public)
  └─ Admins (System administrators)
       ↓
     Relationships
       ↓
Schemes (Government programs)
Expert Services (Expert offerings)
Public Programs (Awareness events)
Contact Messages (User feedback)
```

## Technology Stack

### Backend Framework
- **Spring Boot 3.2.0** - Web application framework
- **Spring Web** - RESTful API development
- **Spring Data JPA** - Object-relational mapping
- **Hibernate** - JPA implementation

### Database
- **MySQL 8.0+** - Relational database
- **JDBC** - Database connectivity

### Code Quality
- **Lombok** - Reduce boilerplate code
- **Jakarta Validation** - Input validation

### Build & Deployment
- **Maven 3.8+** - Project build tool
- **Java 17+** - Programming language

### Additional Features
- **CORS Support** - Cross-origin resource sharing
- **Global Exception Handling** - Unified error responses
- **Application Properties** - Externalized configuration

## API Summary

### Total Endpoints: 37

| Resource | Count | Operations |
|----------|-------|-----------|
| Users | 9 | Register, Login, CRUD, Filter, Activate/Deactivate |
| Schemes | 8 | Create, Read, Update, Delete, Search, Filter |
| Expert Services | 8 | Create, Read, Update, Delete, Search, Filter by Expert |
| Public Programs | 7 | Create, Read, Update, Delete, Search |
| Contacts | 7 | Create, Read, Update, Reply, Status Management |
| **Health** | **1** | **Server Status** |

## Database Tables

1. **users** - User accounts with roles
2. **schemes** - Government agricultural schemes
3. **expert_service** - Services offered by experts
4. **public_program** - Public awareness programs
5. **contact** - User contact inquiries

**Total Tables: 5**
**Total Columns: 50+**
**Relationships: 1 (Expert-Service)**

## Project Statistics

| Metric | Value |
|--------|-------|
| Java Classes | 38 |
| Controller Classes | 6 |
| Service Classes | 5 |
| Repository Interfaces | 5 |
| Entity Classes | 5 |
| DTO Classes | 9 |
| Exception Classes | 4 |
| Configuration Classes | 1 |
| API Endpoints | 37 |
| Database Tables | 5 |
| Documentation Files | 5 |
| Configuration Files | 3 |
| **Total Project Files** | **50+** |

## Directory Structure

```
agriconnect-FSAD17-main/
├── backend/
│   ├── src/main/java/com/agriconnect/agriconnect_backend/
│   │   ├── AgriConnectBackendApplication.java
│   │   ├── config/               (1 file)
│   │   ├── controller/           (6 files)
│   │   ├── service/              (5 files)
│   │   ├── repository/           (5 files)
│   │   ├── entity/               (5 files)
│   │   ├── dto/                  (9 files)
│   │   └── exception/            (4 files)
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   ├── README.md
│   ├── SETUP_GUIDE.md
│   ├── API_DOCUMENTATION.md
│   ├── QUICK_REFERENCE.md
│   └── PROJECT_SUMMARY.md
└── src/                          (React Frontend)
```

## Key Design Patterns

### 1. Layered Architecture
- Separation of concerns across layers
- Easy to test and maintain
- Clear responsibility boundaries

### 2. Repository Pattern
- Data access abstraction
- Easy database switching
- Spring Data JPA implementation

### 3. Service Layer Pattern
- Business logic centralization
- Reusable operations
- Transaction management

### 4. DTO Pattern
- Secure data transfer
- Hide internal entity structure
- Data validation

### 5. Exception Handling Pattern
- Centralized error handling with @RestControllerAdvice
- Consistent error responses
- Proper HTTP status codes

### 6. MVC Pattern
- Model: Entity + DTO
- View: JSON responses
- Controller: HTTP request handling

## Security Considerations

### Current Implementation
- User password storage (plaintext - not recommended for production)
- Role-based access through UserRole enum
- CORS enabled for all origins (configurable)
- Basic input validation

### Recommended Enhancements
1. **JWT Token Authentication** - Instead of credentials in every request
2. **Password Hashing** - BCrypt or Argon2
3. **HTTPS** - Encrypted communication
4. **API Key Authentication** - For third-party integrations
5. **Rate Limiting** - Prevent abuse
6. **Input Sanitization** - Prevent SQL injection
7. **CORS Restrictions** - Limit to specific origins in production

## Performance Optimization

### Current
- Direct database queries
- Eager loading relationships
- No caching mechanism

### Recommended
1. **Spring Cache** - Redis integration
2. **Lazy Loading** - For large data sets
3. **Pagination** - Limit result sets
4. **Database Indexing** - On frequently queried columns
5. **Query Optimization** - Use JPQL efficiently

## Testing Strategy

### Current
- No unit tests included

### Recommended
```
Unit Tests:
  └─ Service layer tests (5 test classes)
  └─ Repository tests (5 test classes)

Integration Tests:
  └─ Controller tests (6 test classes)

Load Testing:
  └─ JMeter or similar
```

## Deployment Options

### Local Development
- Run with `mvn spring-boot:run`
- Direct database connection

### Docker Containerization
```
Dockerfile included for container deployment
docker-compose.yml for multi-container setup
```

### Cloud Platforms
- **AWS** - EC2, RDS, Elastic Beanstalk
- **Azure** - App Service, SQL Database
- **Google Cloud** - Compute Engine, Cloud SQL
- **Heroku** - Platform as a Service

## Frontend Integration

### Connection Points
- Base URL: `http://localhost:8080/api`
- All responses in unified JSON format
- CORS enabled for frontend requests

### Expected Frontend Features
- User registration/login forms
- Scheme browsing and search
- Expert service discovery
- Public program listings
- Contact form for inquiries
- Admin panel for management

## Dependencies

### Maven Dependencies
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- mysql-connector-java
- lombok
- jakarta.validation-api

### External Tools Required
- Java Development Kit (JDK) 17+
- Apache Maven 3.8+
- MySQL Server 8.0+

## Timeline & Status

- **Backend Development** - ✅ Complete
- **Database Schema** - ✅ Complete
- **REST API Endpoints** - ✅ Complete (37 endpoints)
- **Error Handling** - ✅ Complete
- **CORS Configuration** - ✅ Complete
- **Documentation** - ✅ Complete
- **Frontend Integration** - ⏳ Pending (Frontend team)
- **Authentication Enhancement** - ⏳ Future (JWT)
- **Testing & QA** - ⏳ Future
- **Production Deployment** - ⏳ Future

## Getting Started

1. Clone/extract the project
2. Follow SETUP_GUIDE.md for installation
3. Run `mvn clean install`
4. Start with `mvn spring-boot:run`
5. Verify health: `GET http://localhost:8080/api/health`
6. Consult API_DOCUMENTATION.md for endpoint details
7. Use QUICK_REFERENCE.md for quick lookups

## Future Enhancements

1. JWT-based authentication
2. Role-based access control (RBAC)
3. Email notifications
4. File upload support
5. Advanced search with filters
6. Analytics and reporting
7. Mobile app API
8. WebSocket for real-time updates
9. Payment integration
10. Social media integration

## Contributors

Backend Team

## License

This project is part of the AgriConnect initiative for agricultural development.

## Support & Contact

For issues, questions, or suggestions:
- Review documentation files
- Check API_DOCUMENTATION.md
- Consult QUICK_REFERENCE.md
- Review error messages and logs

---

**Project Status:** Backend Development Complete ✅
**Last Updated:** January 2024
**Version:** 1.0.0
