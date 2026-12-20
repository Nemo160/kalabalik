# One image: npm builds the React app, Gradle packs it into the Spring Boot jar, Java runs the jar

FROM node:22-alpine AS frontend
WORKDIR /frontend
COPY frontend/package.json frontend/package-lock.json ./
RUN npm ci
COPY frontend/ ./
RUN npm run build

FROM eclipse-temurin:21-jdk AS backend
WORKDIR /app
# Gradle and the dependencies in their own layer, so a code change doesn't download them again
COPY gradlew settings.gradle build.gradle ./
COPY gradle gradle
RUN ./gradlew dependencies --configuration runtimeClasspath --no-daemon > /dev/null
COPY src src
COPY --from=frontend /frontend/dist frontend/dist
RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=backend /app/build/libs/*.jar app.jar
USER 1000
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
