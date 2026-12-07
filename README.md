# SriAI Demo Project - Flipkart Automation

A comprehensive Maven-based automation framework for testing Flipkart website using Selenium WebDriver, Cucumber BDD, TestNG, and advanced reporting capabilities.

## 🚀 Features

- **Selenium WebDriver** integration with automatic driver management
- **Cucumber BDD** framework for readable test scenarios
- **TestNG** for test execution and parallel testing
- **Cucumber JSON** for QMetry automation import
- **Word Document Generation** with step-by-step test documentation
- **Screenshot Capture** on test pass/fail
- **CI/CD Pipeline** ready with GitHub Actions
- **Cross-browser Testing** (Chrome, Firefox, Edge)
- **Parallel Test Execution**

## 📁 Project Structure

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

## 🛠️ Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browser

## 📦 Dependencies

- **Selenium WebDriver** 4.15.0
- **TestNG** 7.8.0
- **Cucumber** 7.14.0
- **Apache POI** 5.2.4 (for Word documents)
- **WebDriverManager** 5.5.3
- **Log4j** 2.20.0

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd SriAIDemoProject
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

## 🧪 Test Scenarios

### Smoke Tests (@smoke)
- Product search functionality
- Category navigation
- Product filters

### Regression Tests (@regression)
- Add to cart functionality
- User login scenarios
- End-to-end workflows

## 📊 Reporting Features

### 1. QMetry import

Run the XML suite with `mvn -Dtestng.suite=TestNGRunner.xml test`. Select the Cucumber framework in QMetry automation import and upload `test-output/qmetry-reports/Cucumber.json`. The regression and standalone search runners write `CucumberRegression.json` and `FlipkartSearch.json` respectively.

### 2. Word Document Reports
- Step-by-step test execution documentation
- Pass/Fail status for each step
- Screenshots embedded in document
- Test summary with statistics

### 3. Screenshot Capture
- Automatic screenshot on test failure
- Screenshot on test success (configurable)
- Organized in timestamped folders

## 🔧 Configuration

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

### TestNG Configuration
Edit `testng.xml` to:
- Enable/disable test suites
- Configure parallel execution
- Set test parameters

## 🚀 CI/CD Pipeline

The GitHub Actions workflow runs the smoke suite in headless Chrome on pushes and pull requests targeting `main`. You can also start a run from the repository's **Actions** tab using **Run workflow**. Generated reports and diagnostics are uploaded as the `cucumber-test-reports` artifact even when the test step fails.

### Download CI Reports
1. Open the completed run in the repository's **Actions** tab.
2. Download **cucumber-test-reports** from the run summary's **Artifacts** section.
3. Extract the archive and open `target/cucumber-reports/overview-features.html` for the Cucumber summary, or review the HTML, JSON, XML, Word, screenshot, log, and Surefire reports in their respective folders.

### Email CI Reports
The workflow emails `cucumber-test-reports.zip` after each run (including failed test runs) to `srikanthgaddamy28@gmail.com` by default. It contains the generated reports, including Word documents for testcases that ran. The same files are also uploaded as the `cucumber-test-reports` artifact. Configure these repository **Settings → Secrets and variables → Actions → Secrets** before email can be sent. If SMTP settings are missing, the workflow reports a warning and keeps the reports available as an artifact; SMTP delivery errors fail the email step, while report artifacts are uploaded first:

- `SMTP_SERVER` — for Gmail, `smtp.gmail.com`
- `SMTP_PORT` — for Gmail, `465`
- `SMTP_USERNAME` — the Gmail account used to send the email
- `SMTP_PASSWORD` — a Gmail App Password (not the regular account password)
- `SMTP_FROM` — the sender address, usually the same as `SMTP_USERNAME`

For Gmail, enable 2-Step Verification and create an App Password in your Google Account security settings. For branch-specific recipients, create a GitHub Environment named after the branch (for example, `main` or `develop`) under **Settings → Environments**, then add the environment variable `CI_REPORT_EMAIL` there. The workflow selects the environment matching the push/PR target branch, or the branch selected for a manual run. You can optionally override the environment using the `report_environment` input.

For a one-time recipient change, open **Actions → CI → Run workflow**, select a branch, and edit **Report recipient email address(es)**; multiple addresses can be comma-separated. This manual email input takes precedence over `CI_REPORT_EMAIL`. The email includes a link to the workflow run, where the artifact can be downloaded if an email provider rejects a large attachment. The workflow must be committed to the default branch before it appears in Actions; changes on another branch appear after that branch's workflow file is pushed and you select that branch when dispatching.

## 📝 Writing New Tests

### 1. Add Feature File
Create `.feature` file in `src/test/resources/features/`:
```gherkin
Feature: New Feature
  Scenario: New Test Scenario
    Given I am on the homepage
    When I perform an action
    Then I should see expected result
```

### 2. Implement Step Definitions
Create step definition class in `src/test/java/com/sri/automation/stepdefinitions/`:
```java
@Given("I am on the homepage")
public void i_am_on_the_homepage() {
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

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver Issues**
   - Ensure WebDriverManager is properly configured
   - Check browser compatibility

2. **Test Failures**
   - Check screenshots in `test-output/screenshots/`
   - Review logs in `test-output/logs/`
   - Verify element locators

3. **Report Generation**
   - Ensure proper listeners are configured
   - Check file permissions for report directories

## 📞 Support

For issues and questions:
1. Check the logs in `test-output/logs/`
2. Review the Word document reports for detailed step information
3. Examine screenshots for visual debugging

## 🤝 Contributing

1. Fork the repository
2. Create feature branch
3. Add tests for new functionality
4. Ensure all tests pass
5. Submit pull request

## 📄 License

This project is licensed under the MIT License.
