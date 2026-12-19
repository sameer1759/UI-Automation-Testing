# UI Automation Testing

A Playwright with Java automation project using Maven and TestNG.

## Features

- Radio button automation
- Checkbox automation
- Standard dropdown selection
- Autocomplete/suggestion dropdown selection
- Tab and browser window handling
- JavaScript alert handling
- Mouse hover actions
- Iframe handling
- API testing
- Page Object Model structure
- TestNG data providers
- Maven test execution

## Technologies

- Java
- Playwright for Java
- TestNG
- Maven

## Running Tests

Run all tests:

```powershell
mvn clean test
```

Run a specific test class:

```powershell
mvn test -Dtest=Ui_Automation
```

Run the TestNG suite:

```powershell
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

## Test Reports

Surefire reports are available in:

```text
target/surefire-reports/
```
