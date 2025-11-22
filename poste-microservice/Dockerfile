# Start with a base image containing Java runtime
FROM eclipse-temurin:21-jdk

# Information around who maintains the image
LABEL org.opencontainers.image.authors="nour.com"

# ✅ Installer curl pour les healthchecks
RUN apt-get update && apt-get install -y curl && rm -rf /var/lib/apt/lists/*

# Add the application's jar to the image
COPY target/poste-microservice-0.0.1-SNAPSHOT.jar poste-microservice-0.0.1-SNAPSHOT.jar

# ✅ Exposer le port
EXPOSE 9090

# Execute the application
ENTRYPOINT ["java", "-jar", "poste-microservice-0.0.1-SNAPSHOT.jar"]
