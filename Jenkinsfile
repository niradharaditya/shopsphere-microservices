pipeline {
  agent any
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build and Test') { steps { sh 'mvn clean verify' } }
    stage('Build Product Image') { steps { sh 'docker build -f product-service/Dockerfile -t ecommerce-product-service:${BUILD_NUMBER} .' } }
    stage('Publish and Deploy') { steps { echo 'Next lab: configure AWS credentials, ECR login/push, and EKS rollout.' } }
  }
  post { always { archiveArtifacts artifacts: '**/target/*.jar', allowEmptyArchive: true } }
}
