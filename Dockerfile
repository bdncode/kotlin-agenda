# ---------- BUILD STAGE ----------
FROM gradle:8.14.3-jdk21 AS builder

WORKDIR /app

# Copy Gradle wrapper and build files
COPY gradlew .
COPY gradle gradle
COPY build.gradle.kts .
COPY settings.gradle.kts .

# Make wrapper executable
RUN chmod +x gradlew

# Download dependencies first (Docker cache optimization)
RUN ./gradlew dependencies --no-daemon

# Copy source code
COPY src src

# Build Spring Boot jar
RUN ./gradlew bootJar --no-daemon


# ---------- RUNTIME STAGE ----------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy generated jar
COPY --from=builder /app/build/libs/*.jar app.jar

# Spring Boot default port
EXPOSE 8080

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]