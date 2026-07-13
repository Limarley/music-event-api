# ============================================================
# Stage 1: Build
# Uses full Maven + JDK image only for compilation
# ============================================================
FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /app

# Copy pom.xml first to cache dependencies separately from source
# This way, dependencies are only re-downloaded when pom.xml changes
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build the JAR
COPY src ./src
RUN mvn package -DskipTests -B

# ============================================================
# Stage 2: Runtime
# Lean JRE-only image — no Maven, no JDK, no source code
# ============================================================
FROM eclipse-temurin:21-jre-alpine AS runtime

WORKDIR /app

# Non-root user for security — never run containers as root
RUN addgroup -S spring && adduser -S spring -G spring
USER spring

# Copy only the final JAR from the build stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
