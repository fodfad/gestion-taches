# Gestion des tâches : mini-projet DevOps

Application Java (Spring Boot) de gestion de tâches avec une chaîne CI/CD.

## Technologies
- Java 21, Spring Boot, Maven
- Git / GitHub
- Jenkins (pipeline CI/CD)
- Docker, Kubernetes (Minikube)
- SonarQube

## Lancer l'application
    mvn clean package
    java -jar target/gestion-taches-0.0.1-SNAPSHOT.jar

## API REST
| Méthode | URL | Rôle |
|---|---|---|
| GET | /api/taches | Lister les tâches |
| POST | /api/taches | Ajouter une tâche |
| PUT | /api/taches/{id} | Modifier une tâche |
| DELETE | /api/taches/{id} | Supprimer une tâche |

## Auteur
Fadwa Chagwey : ISET Kairouan, DSI
