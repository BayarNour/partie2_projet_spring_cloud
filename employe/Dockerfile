FROM eclipse-temurin:21-jdk

LABEL org.opencontainers.image.authors="nour.com"

RUN apt-get update && apt-get install -y curl && rm -rf /var/lib/apt/lists/*

COPY target/employe-0.0.1-SNAPSHOT.jar employe-0.0.1-SNAPSHOT.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "employe-0.0.1-SNAPSHOT.jar"]
