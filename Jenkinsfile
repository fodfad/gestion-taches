pipeline {

    agent any

    // Outils configurés dans Manage Jenkins > Tools (comme TP5/TP7)
    tools {
        jdk 'jdk21'
        maven 'maven3.6.3'
    }

    environment {
        IMAGE_NAME = 'gestion-taches'
    }

    stages {

        // 1. Récupérer le code depuis GitHub
        stage('Checkout') {
            steps {
                git branch: 'develop',
                    url: 'https://github.com/fodfad/gestion-taches.git'
            }
        }

        // 2. Compiler et packager (le jar)
        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        // 3. Lancer les tests unitaires
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        // 4. Construire l'image Docker (étape nouvelle, hors TP)
        stage('Docker Build') {
            steps {
                sh 'docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} .'
            }
        }
    }

    post {
        success {
            echo 'Pipeline réussie : build, tests et image Docker OK'
        }
        failure {
            echo 'Échec de la pipeline'
        }
    }
}
