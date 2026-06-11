pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK'
    }

    stages {
        stage('Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('Build Project') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Run TestNG Tests') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Pipeline execution completed.'

            junit 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Build and tests passed successfully.'
        }

        failure {
            echo 'Build or tests failed. Check console logs.'
        }
    }
}