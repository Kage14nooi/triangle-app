pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    stages {

        stage('Git Checkout') {
            steps {
                git credentialsId: 'github-credentials',
                    url: 'https://github.com/TON_USERNAME/triangle-app.git',
                    branch: 'main'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install -DskipTests'
            }
        }

        stage('Unit Tests') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t TON_USERNAME_DOCKERHUB/triangle-app:1.0.0 .'
            }
        }

        stage('Push to DockerHub') {
            steps {
                withCredentials([string(credentialsId: 'dockerhub-pass', variable: 'dockerHubPass')]) {
                    bat "docker login -u TON_USERNAME_DOCKERHUB -p %dockerHubPass%"
                    bat 'docker push TON_USERNAME_DOCKERHUB/triangle-app:1.0.0'
                }
            }
        }
    }

    post {
        failure {
            emailext body: 'Le Build $BUILD_NUMBER a échoué',
                     subject: 'Jenkins Build Failed',
                     to: 'ton.email@example.com'
        }
    }
}