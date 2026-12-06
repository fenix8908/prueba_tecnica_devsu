FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build --chown=10001:10001 /app/target/*.jar app.jar
USER 10001:10001

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
