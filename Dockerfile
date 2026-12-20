
# Use Java 17 runtime
FROM eclipse-temurin:17-jre

# Create application directory
WORKDIR /app

# Copy Maven-generated JAR into Docker image
COPY target/*.jar app.jar

# Run Java application
ENTRYPOINT ["java", "-jar", "app.jar"]
