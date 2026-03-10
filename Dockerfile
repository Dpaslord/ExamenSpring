FROM eclipse-temurin:17-jdk-jammy
ARG JAR_FILE=target/ExamenSpringBoot-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app_examenspringboot.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app_examenspringboot.jar"]