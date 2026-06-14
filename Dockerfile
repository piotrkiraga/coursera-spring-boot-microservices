
FROM maven:3.9-eclipse-temurin-17-alpine AS build

LABEL maintainer="Piotr Kiraga <Piotr.Kiraga@gmail.com>"
LABEL description="Courser Spring Boot Microservices - Example project for a Coursera course on Spring Boot and Microservices, and a Spring Boot Admin monitoring server."
LABEL version="0.0.1"

WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp

# Add non-root user
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["java","-jar","/app.jar"]