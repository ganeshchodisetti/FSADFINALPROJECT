# AgriConnect Backend - Java Spring Boot Application

## Overview
AgriConnect Backend is a comprehensive Java Spring Boot application designed to support the AgriConnect platform. It provides RESTful APIs for managing farmers, experts, schemes, services, public programs, and contact messages.

## Features
- **User Management**: Register, login, and manage users (Farmers, Experts, Public, Admins)
- **Scheme Management**: Create, read, update, and delete government schemes for farmers
- **Expert Services**: Manage services offered by agricultural experts
- **Public Programs**: Create and manage awareness programs for the public
- **Contact Management**: Handle and manage contact inquiries from users
- **CORS Support**: Enabled for frontend integration
- **Exception Handling**: Global exception handler for consistent error responses
- **Data Validation**: Input validation using Jakarta Validation

## Technology Stack
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA with Hibernate
- **Build Tool**: Maven

## Quick Start

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Maven 3.8.0 or higher
- MySQL Server 8.0 or higher

### Installation

1. **Create Database**
```bash
mysql -u root -p -e "CREATE DATABASE agriconnect_db;"
```

2. **Update Database Credentials**
Edit `src/main/resources/application.properties`

3. **Build Project**
```bash
mvn clean install
```

4. **Run Application**
```bash
mvn spring-boot:run
```

5. **Test API**
```bash
curl http://localhost:8080/api/health
```

## API Endpoints Summary

### User Endpoints
- POST /users/register
- POST /users/login
- GET /users
- GET /users/{id}
- GET /users/role/{role}

### Scheme Endpoints
- POST /schemes
- GET /schemes
- GET /schemes/{id}
- GET /schemes/search/{keyword}

### Service Endpoints
- POST /services
- GET /services
- GET /services/{id}
- GET /services/search/{keyword}

### Program Endpoints
- POST /programs
- GET /programs
- GET /programs/{id}
- GET /programs/search/{keyword}

### Contact Endpoints
- POST /contacts
- GET /contacts
- GET /contacts/{id}
- GET /contacts/status/{status}

## For Complete Documentation
See the documentation files in the parent directory:
- SETUP_GUIDE.md - Setup instructions
- API_DOCUMENTATION.md - Complete API reference
- QUICK_REFERENCE.md - Developer quick reference
