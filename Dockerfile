# --- Étape 1 : construire le JAR avec Maven ---
FROM maven:3.9.9-eclipse-temurin-17 AS build

# Dossier de travail dans l'image
WORKDIR /app

# Copier la config Maven
COPY pom.xml .

# Télécharger les dépendances (plus rapide pour les builds suivants)
RUN mvn -q -DskipTests dependency:go-offline

# Copier le code source
COPY src ./src

# Construire le JAR Spring Boot
RUN mvn -q -DskipTests package

# --- Étape 2 : image finale légère pour exécuter l'app ---
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Copier le JAR généré depuis l'étape "build"
COPY --from=build /app/target/*.jar app.jar

# Spring Boot écoute sur 8080
EXPOSE 8080

# Commande de démarrage
ENTRYPOINT ["java", "-jar", "app.jar"]
