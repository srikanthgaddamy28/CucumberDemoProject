# SriAI Demo Project - OrangeHRM Automation

A Maven-based automation framework for testing the OrangeHRM demo application using Selenium WebDriver, Cucumber BDD, TestNG, and advanced reporting.

**Application under test:** https://opensource-demo.orangehrmlive.com/web/index.php/auth/login

## Features

- **Selenium WebDriver** integration with automatic driver management
- **Cucumber BDD** framework for readable test scenarios
- **TestNG** for test execution and parallel testing
- **Cucumber JSON** for QMetry automation import
- **Word Document Generation** with step-by-step test documentation
- **Screenshot Capture** on test pass/fail
- **CI/CD Pipeline** ready with GitHub Actions
- **Cross-browser Testing** (Chrome, Firefox, Edge)
- **Parallel Test Execution**

## Project Structure

```
SriAIDemoProject/
├── src/
│   ├── main/
│   │   ├── java/com/sri/automation/
│   │   │   ├── listeners/          # TestNG listeners
│   │   │   ├── pages/              # Page Object Model classes
│   │   │   └── utils/              # Utility classes
│   │   └── resources/
│   │       └── log4j2.xml          # Logging configuration
│   └── test/
│       ├── java/com/sri/automation/
│       │   ├── runners/            # Cucumber test runners
│       │   └── stepdefinitions/    # Cucumber step definitions
│       └── resources/
│           ├── features/           # Cucumber feature files
├── .github/workflows/
│   └── ci-cd.yml                   # GitHub Actions pipeline
├── pom.xml                         # Maven dependencies
├── testng.xml                      # TestNG configuration
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browser

## Dependencies

- **Selenium WebDriver** 4.15.0
- **TestNG** 7.8.0
- **Cucumber** 7.14.0
- **Apache POI** 5.2.4 (for Word documents)
- **WebDriverManager** 6.2.0
- **Log4j** 2.20.0

## Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd CucumberDemoProject_Dev
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Run Tests

#### Run Smoke Tests (Local)
```bash
mvn clean test -Dbrowser=chrome -Denvironment=local
```

#### Run Regression Tests
```bash
mvn clean test -Dbrowser=chrome -Denvironment=local -Dtest=CucumberRegressionRunner
```

#### Run Tests in Headless Mode (CI/CD)
```bash
mvn clean test -Dbrowser=chrome-headless -Denvironment=cicd -Pcicd
```

### 4. View Reports

After test execution, reports are generated in:
- **QMetry import files**: `test-output/qmetry-reports/`
- **Cucumber Reports**: `test-output/cucumber-reports/`
- **Word Documents**: `REPORT_DIR/`
- **Screenshots**: `test-output/screenshots/`
- **Logs**: `test-output/logs/`

## Test Scenarios

Demo credentials: **Admin / admin123**

### Smoke Tests (@smoke)
- Successful login with valid credentials
- Navigate to PIM module
- Search for an employee

### Regression Tests (@regression)
- Login with invalid credentials
- User logout functionality

## Reporting Features

### 1. QMetry import

Run the XML suite with `mvn -Dtestng.suite=TestNGRunner.xml test`. Select the Cucumber framework in QMetry automation import and upload `test-output/qmetry-reports/Cucumber.json`. The regression and standalone login runners write `CucumberRegression.json` and `OrangeHRMLogin.json` respectively.

### 2. Word Document Reports
- Step-by-step test execution documentation
- Pass/Fail status for each step
- Screenshots embedded in document
- Test summary with statistics

### 3. Screenshot Capture
- Automatic screenshot on test failure
- Screenshot on test success (configurable)
- Organized in timestamped folders

## Configuration

### Browser Configuration
Set browser via system property:
```bash
-Dbrowser=chrome          # Chrome browser
-Dbrowser=chrome-headless # Chrome headless
-Dbrowser=firefox         # Firefox browser
-Dbrowser=edge           # Edge browser
```

### Environment Configuration
```bash
-Denvironment=local      # Local execution
-Denvironment=cicd       # CI/CD execution
```

Base URL is configured in `application.yml` and `ConfigReader`:
```
https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
```

### TestNG Configuration
Edit `testng.xml` to:
- Enable/disable test suites
- Configure parallel execution
- Set test parameters

## CI/CD Pipeline

The GitHub Actions workflow runs the smoke suite in headless Chrome on pushes and pull requests targeting `main`. You can also start a run from the repository's **Actions** tab using **Run workflow**. Generated reports and diagnostics are uploaded as the `cucumber-test-reports` artifact even when the test step fails.

### Download CI Reports
1. Open the completed run in the repository's **Actions** tab.
2. Download **cucumber-test-reports** from the run summary's **Artifacts** section.
3. Extract the archive and open `target/cucumber-reports/overview-features.html` for the Cucumber summary, or review the HTML, JSON, XML, Word, screenshot, log, and Surefire reports in their respective folders.

### Email CI Reports
The workflow emails `cucumber-test-reports.zip` after each run (including failed test runs) to `srikanthgaddamy28@gmail.com` by default. Configure these repository **Settings → Secrets and variables → Actions → Secrets** before email can be sent:

- `SMTP_SERVER` — for Gmail, `smtp.gmail.com`
- `SMTP_PORT` — for Gmail, `465`
- `SMTP_USERNAME` — the Gmail account used to send the email
- `SMTP_PASSWORD` — a Gmail App Password (not the regular account password)
- `SMTP_FROM` — the sender address, usually the same as `SMTP_USERNAME`

## Writing New Tests

### 1. Add Feature File
Create `.feature` file in `src/test/resources/features/`:
```gherkin
Feature: New Feature
  Scenario: New Test Scenario
    Given I am on the OrangeHRM login page
    When I login with username "Admin" and password "admin123"
    Then I should be redirected to the dashboard
```

### 2. Implement Step Definitions
Create step definition class in `src/test/java/com/sri/automation/stepdefinitions/`:
```java
@Given("I am on the OrangeHRM login page")
public void i_am_on_the_orangehrm_login_page() {
    // Implementation
}
```

### 3. Add Page Objects
Create page class in `src/main/java/com/sri/automation/pages/`:
```java
public class NewPage {
    // Page elements and methods
}
```

## Troubleshooting

### Common Issues

1. **WebDriver Issues**
   - Ensure WebDriverManager is properly configured
   - Check browser compatibility

2. **Test Failures**
   - Check screenshots in `test-output/screenshots/`
   - Review logs in `test-output/logs/`
   - Verify element locators against the live OrangeHRM demo UI

3. **Report Generation**
   - Ensure proper listeners are configured
   - Check file permissions for report directories

## License

This project is licensed under the MIT License.
