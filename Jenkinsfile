pipeline {
    agent any

    tools {
        maven 'M3'
    }

    environment {
        ARTIFACTORY_SERVER = 'jfrog-server'
        ARTIFACTORY_REPO = 'maven-login-app'
        GROUP_ID = 'com.myconstruction'
        ARTIFACT_ID = 'loginApp'
        VERSION = '1.0.0'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/TU_USUARIO/loginApp.git',
                    credentialsId: 'GITHUB_CREDENTIALS_ID'
            }
        }
        stage('Build & Test') {
            steps {
                bat 'mvn clean install'
            }
        }
        stage('Upload to JFrog') {
            steps {
                script {
                    def server = Artifactory.server(ARTIFACTORY_SERVER)
                    def uploadSpec = """{
                        "files": [{
                            "pattern": "target/*.war",
                            "target": "${ARTIFACTORY_REPO}/${GROUP_ID}/${ARTIFACT_ID}/${VERSION}/"
                        }]
                    }"""
                    server.upload spec: uploadSpec
                }
            }
        }
        stage('Publish War') {
            steps {
                bat 'mvn package'
                archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            }
        }
    }
}
