
pipeline {
    agent any

    options {
        skipStagesAfterUnstable()
    }

    environment {
        DB_CONTAINER = 'jenkins-postgres'
        DB_NAME = 'testdb'
        DB_USER = 'testuser'
        DB_PASSWORD = 'testpass'
    }

    stages {

        stage('Check versions'){
            steps {
                sh 'java -version'
                sh 'mvn -version'
            }
        }
        stage('Build') {
            steps {
                sh '''
                    mvn -B -DskipTests clean package
                '''
            }
        }

        stage('Start PostgreSQL') {
            steps {
                sh '''
                    docker rm -f $DB_CONTAINER 2>/dev/null || true

                    docker run -d \
                      --name $DB_CONTAINER \
                      -e POSTGRES_DB=$DB_NAME \
                      -e POSTGRES_USER=$DB_USER \
                      -e POSTGRES_PASSWORD=$DB_PASSWORD \
                      -p 127.0.0.1:5433:5432 \
                      postgres:16-alpine
                '''

                sh '''
                    for i in $(seq 1 30); do
                        if docker exec $DB_CONTAINER \
                           pg_isready -U $DB_USER -d $DB_NAME; then
                            echo "PostgreSQL is ready!"
                            exit 0
                        fi
                        sleep 2
                    done

                    echo "PostgreSQL did not become ready"
                    exit 1
                '''
            }
        }

        stage('Test') {
            steps {
                sh '''
                    mvn test \
                      -Dspring.datasource.url=jdbc:postgresql://localhost:5433/testdb \
                      -Dspring.datasource.username=testuser \
                      -Dspring.datasource.password=testpass
                '''
            }

            post {
                always {
                    junit allowEmptyResults: true,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t kubemaitykinkar/springboot-backend:${BUILD_NUMBER} .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    sh '''
                        echo "$DOCKER_TOKEN" | docker login \
                            -u "$DOCKER_USER" --password-stdin

                        docker push kubemaitykinkar/springboot-backend:${BUILD_NUMBER}

                        docker logout
                    '''
                }
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    docker compose -f docker-compose.yml down
                    docker compose -f docker-compose.yml up -d --build
                '''
            }
        }
    }

    post {
        always {
            sh '''
                docker rm -f $DB_CONTAINER 2>/dev/null || true
            '''
        }

        success {
            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true
        }
    }
}
