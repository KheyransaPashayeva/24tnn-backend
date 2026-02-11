# 1. Mərhələ: Build
FROM eclipse-temurin:17-jdk-alpine as build
WORKDIR /app
COPY . .

# Windows-dan gələn sətir sonluqlarını düzəltmək və icazə vermək üçün:
RUN apk add --no-cache dos2unix && dos2unix gradlew && chmod +x gradlew

# Testləri keçərək build etmək
RUN ./gradlew build -x test --no-daemon

# 2. Mərhələ: Run
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Build qovluğundan JAR faylını götürürük
COPY --from=build /app/build/libs/*SNAPSHOT.jar app.jar

EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]