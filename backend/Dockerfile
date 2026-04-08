FROM openjdk:17-jdk-slim
LABEL maintainer="AgriConnect Team"

WORKDIR /app

# Copy Maven files
COPY target/agriconnect-backend-1.0.0.jar app.jar

# Expose port
EXPOSE 8080

# Set environment variables
ENV SPRING_DATASOURCE_URL=jdbc:mysql://mysql-db:3306/agriconnect
ENV SPRING_DATASOURCE_USERNAME=agriconnect_user
ENV SPRING_DATASOURCE_PASSWORD=secure_password
ENV SPRING_JPA_HIBERNATE_DDL_AUTO=update

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
