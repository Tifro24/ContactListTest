# Contact List Application — Test Strategy

## 1. Objective

The objective is to assess the reliability of selected Contact List application functions, focusing on account registration, authentication, contact management and protection of user-specific data.

The test suite aims to identify functional defects, validation failures and access-control issues through automated API and browser tests.

Testing provides evidence about the behaviours covered; it does not guarantee that the application is free of defects or security vulnerabilities.

## 2. Scope

### API Testing

Implemented coverage includes:

- User registration and login
- Valid and invalid authentication
- Creating and retrieving contacts
- Rejecting contacts with missing required fields
- Deleting contacts and verifying that they cannot be retrieved
- Rejecting missing or invalid authentication tokens
- Preventing one user from retrieving another user's contact

### UI Testing

Implemented coverage includes:

- Displaying the login form
- Successful login and navigation
- Invalid login error messaging
- Creating a contact and verifying the correct name and email in the Contact List
- Opening and validating contact details
- Deleting a contact through the UI and verifying deletion

### Not Covered in the Current Automated Suite

- Contact editing and updating
- Full UI registration and logout journeys
- Comprehensive boundary and accessibility testing
- Performance and load testing
- Full security penetration testing

These may be considered for future development but are not part of the completed portfolio scope.

## 3. Test Approach

### API Automation

Java 21, Java HttpClient, Cucumber and JUnit 5 are used to validate REST API responses and resource state.

The API tests focus on status codes, returned data, negative inputs and access restrictions.

API automation is prioritised for backend validation because it generally offers faster execution and more focused failure diagnosis than browser-based testing.

### UI Automation

Selenium WebDriver with Java is used to automate selected browser interactions.

The Page Object Model separates element locators and browser actions from Cucumber step definitions and assertions.

Explicit waits handle asynchronous element availability. Headless Chrome supports automated execution in CI.

### Hybrid Test Design

API requests prepare test accounts and contacts when the UI setup itself is not under test.

For example, the contact-deletion UI scenario creates the contact through the API, deletes it through Selenium and verifies the outcome through both UI and API checks.

This reduces unnecessary UI dependencies while preserving meaningful user-facing test coverage.

## 4. Key Risks

**Authentication and authorisation — High**

Unauthorised users may gain access to private contact information.

**Data integrity — High**

Contact information may be incorrectly created, returned, displayed or deleted.

**Core functionality — High**

Failures in registration, login or contact management could prevent users from completing important tasks.

**External environment availability — Medium**

The hosted practice application may be unavailable or behave inconsistently, affecting automated test execution.

## 5. Test Data Management

- Each scenario creates the accounts and resources required for its execution.
- Unique user emails are generated to minimise collisions.
- API-based setup is reused for selected UI scenarios.
- PicoContainer manages shared state within each Cucumber scenario.
- Cucumber hooks attempt to delete test users after execution.
- Cleanup failures are reported so they are not silently ignored.

## 6. Test Execution and Reporting

The regression suite can run locally through Maven and through GitHub Actions.

GitHub Actions is configured to execute the suite on Ubuntu 24.04 using Java 21 and headless Chrome.

Cucumber HTML and Maven Surefire reports are retained as downloadable workflow artifacts.

## 7. Limitations

The automated suite uses a publicly hosted practice application without access to its source code, database or server logs.

Its coverage is intentionally selective and does not represent a comprehensive functional or security audit.

Some failures may be caused by external service availability rather than defects in the automation framework.