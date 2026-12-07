
def call(String testSuite, String environment) {

    echo 'Checking Jenkins Agent details'
    bat 'hostname'
    bat 'whoami'
    bat 'java -version'

    echo 'Installing dependencies'
    bat 'call npm ci'

    echo "Selected Suite: ${testSuite}"
    echo "Selected Environment: ${environment}"

    bat "call npm run ${testSuite}"
}
