
def call(String testSuite, String environment) {

    echo 'Checking Jenkins Agent details'

    bat 'hostname'
    bat 'whoami'
    bat 'java -version'

    echo 'Installing dependencies'

    bat 'call npm ci'

    echo "Selected Suite: ${testSuite}"
    echo "Selected Environment: ${environment}"

    // Configure report directories
    env.PLAYWRIGHT_REPORT_DIR = 'playwright-report'
    env.PLAYWRIGHT_RESULTS_DIR = 'test-results'

    // Create report directories
    bat '''
        if not exist "playwright-report" mkdir "playwright-report"
        if not exist "test-results" mkdir "test-results"
    '''

    // Execute selected test suite
    bat "call npm run ${testSuite}"
}
