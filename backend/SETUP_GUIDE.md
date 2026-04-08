# AgriConnect Backend Setup Guide

## Prerequisites

Before setting up the AgriConnect backend, ensure you have the following installed:

1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify: `java -version`

2. **Apache Maven 3.8.0 or higher**
   - Download from: https://maven.apache.org/download.cgi
   - Verify: `mvn -version`

3. **MySQL Server 8.0 or higher**
   - Download from: https://www.mysql.com/downloads/
   - Verify: `mysql --version`

4. **Git** (optional, for cloning the repository)
   - Download from: https://git-scm.com/

## Installation Steps

### Step 1: Database Setup

1. Start MySQL Server
   ```bash
   # On Windows (if installed as service)
   net start MySQL80
   
   # On macOS
   brew services start mysql
   
   # On Linux
   sudo systemctl start mysql
   ```

2. Create Database and User
   ```bash
   mysql -u root -p
   ```
   
   Then execute:
   ```sql
   CREATE DATABASE agriconnect;
   CREATE USER 'agriconnect_user'@'localhost' IDENTIFIED BY 'secure_password';
   GRANT ALL PRIVILEGES ON agriconnect.* TO 'agriconnect_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. Update `application.properties` file with your database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/agriconnect
   spring.datasource.username=agriconnect_user
   spring.datasource.password=secure_password
   ```

### Step 2: Backend Setup

1. Navigate to the backend folder:
   ```bash
   cd backend
   ```

2. Clean and Build the project:
   ```bash
   mvn clean install
   ```

3. Run the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
   
   Or using Java directly:
   ```bash
   java -jar target/agriconnect-backend-1.0.0.jar
   ```

### Step 3: Verify Installation

Once the server starts, you should see:
```
AgriConnect Backend API started on http://localhost:8080
```

Test the health endpoint:
```bash
curl http://localhost:8080/api/health
```

Expected response:
```json
{
  "success": true,
  "message": "AgriConnect Backend API is running",
  "data": "Server Status: Online",
  "timestamp": "2024-01-15T10:30:45.123"
}
```

## Configuration

### application.properties File

Key configurations:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/agriconnect
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true

# Logging
logging.level.root=INFO
logging.level.com.agriconnect=DEBUG
```

### CORS Configuration

The application includes CORS configuration for frontend integration:
- Allowed Origins: All (`*`)
- Allowed Methods: GET, POST, PUT, DELETE, OPTIONS
- Allowed Headers: All
- Max Age: 3600 seconds

Modify `CorsConfig.java` to restrict origins for production:
```java
.allowedOrigins("http://localhost:3000", "https://yourdomain.com")
```

## Running with Docker

1. Build Docker image:
   ```bash
   docker build -t agriconnect-backend .
   ```

2. Run with Docker Compose:
   ```bash
   docker compose up
   ```

   If your Docker installation still uses the legacy standalone Compose binary, use:
   ```bash
   docker-compose up
   ```

   On Windows, install Docker Desktop first and restart your terminal before running this command.

   If you run this from the repository root, change into the backend folder first:
   ```bash
   cd backend
   docker compose up
   ```

## Troubleshooting

### Port 8080 Already in Use
```bash
# Find process using port 8080
lsof -i :8080

# Or kill the process
kill -9 <PID>
```

### Database Connection Error
- Verify MySQL is running
- Check database credentials in `application.properties`
- Ensure database `agriconnect` exists

### Maven Build Failure
```bash
# Clear Maven cache
mvn clean install -DskipTests

# Update Maven dependencies
mvn dependency:resolve
```

### Permission Denied (on Linux/macOS)
```bash
chmod +x mvnw
```

## Next Steps

1. Initialize sample data (see initial-data.sql)
2. Review API documentation (see API_DOCUMENTATION.md)
3. Configure frontend to connect to http://localhost:8080
4. Start developing features

## Support

For issues or questions:
- Check the API documentation
- Review the quick reference guide
- Consult the project summary
