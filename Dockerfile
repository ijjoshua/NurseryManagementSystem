# Multi-stage build for Nursery School Management System

# Stage 1: Build
FROM maven:3.8.7-openjdk-17-slim AS build
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM openjdk:17-jdk-slim

# Install JavaFX dependencies
RUN apt-get update && apt-get install -y \
    libgl1-mesa-glx \
    libglu1-mesa \
    libxext6 \
    libxrender-dev \
    libxtst6 \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Copy jar from build stage
COPY --from=build /app/target/*.jar app.jar

# Expose port (if needed for future web version)
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "--module-path", "/usr/lib/jvm/java-17-openjdk-amd64/lib", \
           "--add-modules", "javafx.controls,javafx.fxml", \
           "-jar", "app.jar"]

