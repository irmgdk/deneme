pipeline {
    agent any

    parameters {
        string(name: 'URL_TO_TEST',
               defaultValue: 'https://example.com',
               description: 'Test edilecek URL')
    }

    stages {
        stage('Checkout') {
            steps {
                echo "1. Repository'den kodlar alınıyor..."
                checkout([
                    $class: 'GitSCM',
                    branches: [[name: '*/main']],
                    extensions: [],
                    userRemoteConfigs: [[url: 'https://github.com/Pipeline.git']]
                ])git push -u origin main
            }
        }

        stage('Detect Project Type') {
            steps {
                script {
                    echo "2. Proje tipi tespit ediliyor..."

                    if (fileExists('pom.xml')) {
                        echo "🔍 Maven projesi tespit edildi"
                        env.PROJECT_TYPE = 'MAVEN'
                    } else if (fileExists('build.gradle')) {
                        echo "🔍 Gradle projesi tespit edildi"
                        env.PROJECT_TYPE = 'GRADLE'
                    } else if (fileExists('package.json')) {
                        echo "🔍 Node.js projesi tespit edildi"
                        env.PROJECT_TYPE = 'NODE'
                    } else {
                        echo "⚠️ Proje tipi tespit edilemedi"
                        env.PROJECT_TYPE = 'UNKNOWN'
                    }
                }
            }
        }

        stage('Build & Test') {
            steps {
                script {
                    echo "3. Build ve Test işlemleri..."
                    echo "Test URL: ${params.URL_TO_TEST}"

                    if (env.PROJECT_TYPE == 'MAVEN') {
                        echo "Maven build başlıyor..."

                        // Maven kurulu mu kontrol et
                        sh '''
                            if command -v mvn &> /dev/null; then
                                echo "Maven found"
                                mvn --version
                            else
                                echo "Maven not found, installing..."
                                # Maven installation logic
                            fi
                        '''

                        // Test URL'sini environment variable olarak set et
                        withEnv(["TEST_URL=${params.URL_TO_TEST}"]) {
                            try {
                                sh 'mvn clean test'
                                echo "✅ Maven testleri başarılı"
                            } catch (Exception e) {
                                echo "❌ Maven testleri başarısız"
                                currentBuild.result = 'FAILURE'
                                error("Build failed")
                            }
                        }

                    } else if (env.PROJECT_TYPE == 'GRADLE') {
                        echo "Gradle build başlıyor..."
                        // Gradle komutları
                    } else {
                        echo "⚠️ Standart build işlemi uygulanıyor"
                        // Genel build komutları
                    }
                }
            }
        }

        stage('URL Accessibility Check') {
            steps {
                script {
                    echo "4. URL erişilebilirlik kontrolü..."

                    // Python/PowerShell/Curl ile basit URL kontrolü
                    sh '''
                        echo "Testing ${URL_TO_TEST}..."

                        # Curl ile kontrol
                        if curl -s --head --request GET "${URL_TO_TEST}" | grep "200 OK" > /dev/null; then
                            echo "✅ URL is accessible (HTTP 200)"
                        else
                            echo "❌ URL is NOT accessible"
                            exit 1
                        fi
                    '''
                }
            }
        }

        stage('Deploy') {
            when {
                expression { currentBuild.result == 'SUCCESS' }
            }
            steps {
                echo "5. Deploy işlemi..."
                script {
                    // Basit deploy simülasyonu
                    sh '''
                        echo "📦 Creating deployment package..."
                        echo "🚚 Deploying to server..."
                        echo "✅ Deployment completed successfully!"
                    '''
                }
            }
        }
    }

    post {
        always {
            echo "=== BUILD REPORT ==="
            echo "Job: ${env.JOB_NAME}"
            echo "Build: ${env.BUILD_NUMBER}"
            echo "Status: ${currentBuild.currentResult}"
            echo "URL Tested: ${params.URL_TO_TEST}"
            echo "==================="

            // Temizlik
            sh 'echo "Cleaning up..."'
        }

        success {
            echo "🎉 SUCCESS: Pipeline completed!"
        }

        failure {
            echo "❌ FAILURE: Pipeline failed!"
        }
    }
}
