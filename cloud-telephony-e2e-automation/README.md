# Cloud Telephony E2E Automation Suite

End-to-end **UI + API** test automation framework for a cloud telephony SaaS platform (messaging, campaigns, auto dialer, call routing).

Built with **Java, Selenium WebDriver, Cucumber BDD, TestNG, REST Assured, Apache POI, Jenkins, and Allure**.

## Framework Highlights

- **Page Object Model (POM)** for UI modules
- **Cucumber BDD** with Gherkin feature files
- **REST Assured** API suite (auth, CRUD, SLA, negative tests)
- **Data-driven** campaign credentials via **Apache POI** (Excel)
- **WebDriverManager** for automatic driver setup
- **Screenshot on failure** in Cucumber hooks
- **Jenkinsfile** for CI/CD integration
- **Allure** reporting support

## Tech Stack

| Layer | Tools |
|-------|-------|
| UI | Selenium 4, POM, Explicit Waits |
| API | REST Assured, JSON Schema |
| BDD | Cucumber 7, Gherkin |
| Build | Maven, TestNG |
| Data | Apache POI (.xlsx) |
| CI/CD | Jenkins, Allure |

## Project Structure

```
src/test/java/com/sahil/telephony/
├── api/          # REST Assured API clients & tests
├── hooks/        # Cucumber setup/teardown
├── pages/        # Page Object classes
├── runners/      # TestNG + Cucumber runner
├── steps/        # Step definitions
└── utils/        # Driver, config, Excel reader

src/test/resources/
├── features/     # Gherkin feature files
├── testdata/     # Excel test data
├── config.properties
└── testng.xml
```

## Prerequisites

- Java 17+
- Maven 3.9+
- Chrome browser

## Run Tests

```bash
# Full suite (UI BDD + API)
mvn clean test

# Headless mode
mvn clean test -Dheadless=true

# API tests only
mvn test -Dtest=TelephonyApiTest
```

## Configuration

Edit `src/test/resources/config.properties`:

```properties
browser=chrome
headless=false
base.ui.url=https://www.saucedemo.com/
base.api.url=https://reqres.in/api
api.timeout.ms=5000
```

> **Note:** Demo public URLs are used for portfolio demonstration. In production, point `base.ui.url` and `base.api.url` to your telephony SaaS environment.

## Reports

- Cucumber HTML: `target/cucumber-reports/report.html`
- TestNG: `target/surefire-reports/`
- Allure: `mvn allure:serve` (requires Allure CLI)

## Author

**Sahil Hajare** — QA Automation Engineer  
[GitHub](https://github.com/sahilh9) | [LinkedIn](https://linkedin.com/in/sahil-hajare)
