# ---- Build Stage ----
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# Copy Maven wrapper and pom
COPY .mvn/ .mvn/
COPY mvnw.cmd mvnw pom.xml ./

# Make mvnw executable (Linux)
RUN chmod +x mvnw 2>/dev/null; \
    sed -i 's/\r$//' mvnw 2>/dev/null; \
    ./mvnw dependency:resolve -q || true

# Copy source and build
COPY src/ src/
RUN ./mvnw package -DskipTests -q

# ---- Runtime Stage ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Security: run as non-root
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Copy the built JAR
COPY --from=build /app/target/*.jar app.jar

# Expose port (Render sets PORT env var)
EXPOSE 5000

# JVM tuning for containers (Render free tier has 512MB RAM)
ENTRYPOINT ["java", \
  "-XX:+UseContainerSupport", \
  "-XX:MaxRAMPercentage=75.0", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-jar", "app.jar"]
