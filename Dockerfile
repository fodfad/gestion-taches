# Image de base : Java 21 (JRE seulement, plus léger que le JDK)
FROM eclipse-temurin:21-jre

# Dossier de travail dans le conteneur
WORKDIR /app

# Copier le jar construit par Maven dans l'image
COPY target/gestion-taches-0.0.1-SNAPSHOT.jar app.jar

# Port utilisé par l'application
EXPOSE 8080

# Commande de démarrage (la même qu'en local)
ENTRYPOINT ["java", "-jar", "app.jar"]
