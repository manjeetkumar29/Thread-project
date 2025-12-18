# --- Build stage ---
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /app
COPY . .
RUN mvn -q -DskipTests package

# --- Runtime stage ---
FROM eclipse-temurin:11-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Pick up platform port if set, fallback to 8080
ENV SERVER_PORT=${PORT:-8080}

# Optional: be memory-friendly on small instances
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75.0"

EXPOSE 8080

CMD ["java","-jar","/app/app.jar"]
