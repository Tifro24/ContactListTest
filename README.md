# Contact List SDET Portfolio

## Project Overview

A Java-based API and UI test automation framework for the [Thinking Tester Contact List application](https://thinking-tester-contact-list.herokuapp.com/).

The project uses Cucumber, JUnit 5, Java HttpClient and Selenium WebDriver to automate functional, negative and security-focused test scenarios covering user registration, authentication and contact management.

The framework demonstrates reusable test architecture, dependency injection, Page Object Model design, scenario-isolated test data, automated cleanup and CI execution through GitHub Actions.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Automation development |
| Maven | Build and dependency management |
| Cucumber | Behaviour-driven test scenarios |
| JUnit 5 | Assertions and test execution |
| Java HttpClient | REST API requests |
| Jackson | JSON serialisation and deserialisation |
| Selenium WebDriver | Browser automation |
| PicoContainer | Dependency injection and scenario-scoped object sharing |
| Lombok | Reducing Java boilerplate |
| GitHub Actions | Automated regression execution and reporting |

## Test Coverage

### API Automation

- Successful registration and authentication
- Valid and invalid login attempts
- Contact creation and retrieval
- Validation of missing required contact fields
- Contact deletion and retrieval verification
- Requests with missing or invalid authentication tokens
- Cross-user access control, ensuring users cannot access another user's contacts

### UI Automation

- UI-001: Verify login form elements are displayed
- UI-002: Successfully log in with valid credentials
- UI-003: Reject invalid login credentials and display an error
- UI-004: Create a contact through the UI and verify it appears in the Contact List
- UI-005: Delete an existing contact through the UI, with UI and API verification

The suite combines API-based test setup with Selenium-based user interactions where appropriate.

## Framework Architecture

The project separates API communication, browser interactions, scenario state and test assertions.

| Component | Responsibility |
|---|---|
| `ApiClient` | Reusable HTTP GET, POST and DELETE operations |
| Step Libraries | Application-specific API requests and response validation |
| Step Definitions | Connect Cucumber steps to Java automation |
| `ScenarioContext` | Shares scenario-specific credentials, tokens, IDs and responses |
| `BrowserContext` | Manages Selenium WebDriver lifecycle |
| Page Objects | Encapsulate browser locators and interactions |
| `UiHooks` | Starts and closes browser sessions |
| `TestHooks` | Deletes test accounts after execution |
| Request/Response Models | Represent API payloads using Java objects |

PicoContainer manages scenario-scoped dependencies without relying on static shared test state.

### Design Decisions

**Reusable API Client:** Centralises HTTP request handling and reduces duplication.

**Page Object Model:** Keeps Selenium locators and browser interactions separate from Cucumber assertions.

**Test Isolation:** Each scenario creates its own test accounts and required resources.

**Hybrid API/UI Automation:** Uses APIs for efficient setup and cleanup while reserving Selenium for the UI functionality under test.

**Automated Cleanup:** Cleanup attempts continue when an individual account deletion fails, with failures reported after the attempts.

**Cross-Layer Verification:** Selected UI tests also verify backend resource state through API requests.

## Running the Tests

### Prerequisites

- Java JDK 21
- Apache Maven
- Google Chrome for UI scenarios
- Internet access to the hosted Contact List application

### Command Line

Clone the repository and enter the project directory:

```bash
git clone https://github.com/Tifro24/ContactListTest.git
cd ContactListTest
```

Run the complete regression suite:

```bash
mvn clean test
```

Run the suite using headless Chrome:

```bash
mvn clean test -Dheadless=true
```

### IntelliJ IDEA

1. Open the project in IntelliJ.
2. Open the Maven tool window.
3. Expand Lifecycle.
4. Execute `clean`, followed by `test`.

### Test Reports

- Cucumber HTML: `target/cucumber-report.html`
- Maven Surefire: `target/surefire-reports/`

## Continuous Integration

The project uses GitHub Actions to execute the regression suite automatically.

The workflow is triggered by:

- Pushes to `main`
- Pull requests targeting `main`
- Manual execution through GitHub Actions

### CI Environment

- Ubuntu 24.04
- Eclipse Temurin JDK 21
- Maven
- Headless Google Chrome

### Reports

The workflow uploads Cucumber HTML and Maven Surefire reports as downloadable GitHub Actions artifacts.

Artifacts are configured for seven-day retention.

## Test Documentation

- [Test Strategy](docs/test-strategy.md)
- [Test Cases](docs/test-cases.md)

## Known Limitations

- Tests depend on a publicly hosted application, which may experience outages or environmental instability.
- No access to the application's database, backend source code or server logs.
- The suite targets selected functional and access-control scenarios rather than exhaustive application coverage.
- The project is an automation learning and portfolio exercise, not a production security audit.

## Project Status

- [x] Test strategy and test cases
- [x] API automation framework
- [x] Reusable framework components and dependency injection
- [x] Functional, negative and security-focused API scenarios
- [x] Selenium UI automation
- [x] Automated test-data cleanup
- [x] GitHub Actions CI
- [x] Downloadable regression reports
- [x] Final portfolio assessment

The core portfolio implementation is complete. Further enhancements may be added as separate learning exercises.