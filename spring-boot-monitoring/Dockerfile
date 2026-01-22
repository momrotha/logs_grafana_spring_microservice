# -------- Build stage --------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace/app

# Copy gradle wrapper & config
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./

RUN chmod +x gradlew

# Copy source code
COPY src src

# Build Spring Boot jar
RUN ./gradlew clean bootJar -x test --no-daemon --stacktrace

# -------- Runtime stage --------
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /workspace/app/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
