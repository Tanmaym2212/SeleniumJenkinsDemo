pipeline{
    agent any
    tools{
        jdk 'JDK21'
        maven 'Maven'
    }
    stages{
        stages('Git Checkout'){
            steps{
                git branch: 'main',
                url:'https://github.com/Tanmaym2212/SeleniumJenkinsDemo.git'
            }
        }
        stage('Selenium Testing'){
            steps{
                bat 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Pipeline Executed Successfully!'
        }

        failure {
            echo 'Pipeline Execution Failed!'
        }
    }
}