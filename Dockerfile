# Multi-stage Dockerfile for building and running the Spring Boot app

# 1) Build with Maven
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml ./
COPY src ./src

# Use Maven to build the fat jar (skip tests for faster image builds)
RUN mvn -B -DskipTests package

# 2) Runtime image
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy the packaged jar from the build stage. Uses wildcard so artifact name doesn't matter.
COPY --from=build /workspace/target/*.jar app.jar

# Expose default Spring Boot port
EXPOSE 8083

# Run the application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
