# Use Eclipse Temurin JDK 17 as base
FROM eclipse-temurin:17-jdk-jammy

# Set working directory
WORKDIR /app

# Copy the built jar
COPY build/libs/*.jar app.jar

# Expose the application port
EXPOSE 8083

# Run the application
ENTRYPOINT ["java","-jar","/app/app.jar"]
