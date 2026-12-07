FROM gradle:8.14-jdk21 AS build

WORKDIR /app

COPY . .

RUN chmod +x ./gradlew \
    && ./gradlew :application:clean :application:bootJar --no-daemon

FROM eclipse-temurin:21-jre

RUN apt-get update \
    && apt-get install -y --no-install-recommends ffmpeg \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY --from=build /app/application/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]