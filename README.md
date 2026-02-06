# Selenium Salesforce Automation Framework

Enterprise-level test automation framework built with Selenium, Java, Maven, and TestNG for Salesforce CRM login page testing.

## Tech Stack

- **Java 11**
- **Selenium WebDriver 4.15.2**
- **TestNG 7.8.1**
- **Maven**
- **WebDriverManager**

## Project Structure

```
src/test/java/
├── pages/
│   └── LoginPage.java          # Page Object Model for Login page
└── tests/
    └── LoginTest.java          # TestNG test suite
pom.xml                          # Maven dependencies
testng.xml                       # TestNG configuration
```

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browser

## Setup

```bash
# Clone the repository
git clone https://github.com/umavaja1/RICE_PORT_Prompt_SeleniumFramework__KimiCode.git

# Navigate to project
cd RICE_PORT_Prompt_SeleniumFramework__KimiCode

# Install dependencies
mvn clean install
```

## Running Tests

```bash
# Run all tests
mvn test

# Run with specific browser (chrome/firefox/edge)
mvn test -Dbrowser=chrome
```

## Test Coverage

### Valid Test Cases
- Login with valid credentials
- Login with "Remember Me" functionality
- Password field masking verification
- Clear fields functionality

### Invalid Test Cases
- Invalid username
- Invalid password
- Both credentials invalid
- Empty username field
- Empty password field
- Both fields empty
- Invalid email format

## Environment Variables

Set credentials via environment variables:

```bash
export SF_USERNAME="your-salesforce-username"
export SF_PASSWORD="your-salesforce-password"
```

## Configuration

Edit `testng.xml` to configure:
- Browser type (chrome/firefox/edge)
- Parallel execution settings
- Test suite parameters

## Page Object Model

The framework follows Page Object Model pattern with:
- `@FindBy` annotations for element identification (XPath only)
- PageFactory initialization
- Reusable action methods
- Explicit waits using WebDriverWait
- Structured exception handling
