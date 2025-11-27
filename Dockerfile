FROM eclipse-temurin:21-jdk
WORKDIR /app
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} devices-api-1.0.0.jar
ENTRYPOINT ["java","-jar","/app/devices-api-1.0.0.jar"]
