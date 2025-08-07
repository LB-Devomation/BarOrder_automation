
# BarOrderHelper Automation Project

This project provides a complete test automation framework for the **BarOrderHelper** Android app using:

- ✅ Java
- ✅ TestNG
- ✅ Appium
- ✅ Page Object Model (POM)
- ✅ Allure Reports
- ✅ Jenkins CI Integration

---

## 📁 Project Structure

```
BarOrder_automation/
├── app/                         # APK file
├── logs/                        # Logs
├── screenshots/                 # Failure screenshots
├── pom.xml                      # Maven configuration
├── testng.xml                   # TestNG suite definition
├── run_tests.sh                 # Shell script to run tests locally
├── Jenkinsfile                  # CI pipeline for Jenkins
├── README.md                    # This file
└── src/
    ├── main/java/com/barorder/
    │   ├── base/                # BaseTest.java
    │   ├── pages/               # Page Object Model classes
    │   └── utils/               # Driver, Logger, Screenshot utility
    └── test/java/com/barorder/tests/
        ├── LoginTest.java
        ├── InvalidLoginTest.java
        ├── RegistrationTest.java
        ├── NavigationTest.java
        ├── OrderTest.java
        ├── OrderHistoryTest.java
        └── LogoutTest.java
```

---

## ▶️ How to Run Tests Locally

### Prerequisites
- Java JDK 11+
- Maven
- Android Emulator running (named `emulator-5554`)
- Appium server running locally (`http://127.0.0.1:4723`)
- [Allure CLI](https://docs.qameta.io/allure/#_installing_a_commandline)

### Run Tests
```bash
./run_tests.sh
```

This script will:
- Run all tests using Maven + TestNG
- Generate and serve an Allure report

---

## 🧪 How to Generate Allure Reports Manually

```bash
mvn clean test
allure serve allure-results
```

---

## 🤖 Jenkins Integration

1. Install plugins:
   - Allure Jenkins Plugin
   - JUnit Plugin
2. Configure global tools:
   - JDK
   - Maven (`Maven_3`)
   - Allure Commandline
3. Use the included `Jenkinsfile` in a Jenkins pipeline project.

---

## 🔍 Notes

- All Page Object Models use best practices and readable locators
- All test flows include real UI assertions
- Screenshots are captured automatically on failure

---

## ✅ Supported Test Scenarios

- Login with valid credentials
- Login with invalid credentials
- User registration
- Navigation check
- Order placement
- Order history viewing
- User logout

---

## 📩 Questions?

Feel free to reach out for:
- Docker setup
- CI/CD integration
- Cross-platform support
