# Use Eclipse Temurin JDK 17 as base
FROM eclipse-temurin:17-jdk-jammy

# Set the working directory
WORKDIR /app

# Copy the built jar from the build/libs directory
COPY build/libs/*.jar app.jar

# Expose the application port
EXPOSE 8081

# Run the application
ENTRYPOINT ["java","-jar","/app/app.jar"]
