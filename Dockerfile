# 1. Mərhələ: Build mərhələsi
FROM eclipse-temurin:17-jdk-alpine as build
WORKDIR /app
COPY . .
# Gradle ilə layihəni build edirik (testləri keçərək)
RUN ./gradlew build -x test

# 2. Mərhələ: Run mərhələsi
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]