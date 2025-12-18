FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

COPY target/auth-api-0.0.1-SNAPSHOT.jar /app/auth-api-0.0.1-SNAPSHOT.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "auth-api-0.0.1-SNAPSHOT.jar"]