
#!/bin/bash
echo "Running Appium tests..."
mvn clean test
echo "Generating Allure report..."
allure serve allure-results
