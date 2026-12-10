pipeline {
  agent any

  environment {
    // A REMPLACER par ton username DockerHub
    DOCKERHUB_USER = 'ton-username-dockerhub'
    IMAGE_TAG      = "${env.BUILD_NUMBER}"
  }

  stages {

    stage('Checkout') {
      steps {
        checkout scm
      }
    }

    stage('Maven') {
      steps {
        dir('backend') {
          sh 'mvn -B clean package -DskipTests'
        }
      }
    }

    // Stage SonarQube : a ajouter quand SonarQube est configure (Atelier du prof) :
    // stage('SonarQube') {
    //   steps {
    //     dir('backend') {
    //       withSonarQubeEnv('sonar') { sh 'mvn -B sonar:sonar' }
    //     }
    //   }
    // }

    stage('Build Image') {
      steps {
        sh 'docker build -t $DOCKERHUB_USER/demo-backend:$IMAGE_TAG  -t $DOCKERHUB_USER/demo-backend:latest  ./backend'
        sh 'docker build -t $DOCKERHUB_USER/demo-frontend:$IMAGE_TAG -t $DOCKERHUB_USER/demo-frontend:latest ./frontend'
      }
    }

    stage('Push DockerHub') {
      steps {
        // 'dockerhub-credentials' = ID du credential Jenkins (Username with password)
        withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials',
                                          usernameVariable: 'DH_USER',
                                          passwordVariable: 'DH_PASS')]) {
          sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
          sh 'docker push $DOCKERHUB_USER/demo-backend:$IMAGE_TAG'
          sh 'docker push $DOCKERHUB_USER/demo-backend:latest'
          sh 'docker push $DOCKERHUB_USER/demo-frontend:$IMAGE_TAG'
          sh 'docker push $DOCKERHUB_USER/demo-frontend:latest'
        }
      }
    }
  }

  post {
    always {
      sh 'docker logout || true'
    }
  }
}
