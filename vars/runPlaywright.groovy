def call() {
    echo 'Starting Playwright execution'

    sh 'npm install'

    sh 'npx playwright install --with-deps'

    sh 'npx playwright test'

    echo 'Playwright execution completed'
}
