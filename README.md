# Selenium Java Testing Framework

This directory contains a robust, modular Selenium framework built with Java, Maven, and TestNG. It follows the **Page Object Model (POM)** design pattern for maintainability and scalability.

## 📂 Project Structure

```
framework/
├── pom.xml                 # Maven dependencies and configuration
├── src/
│   ├── main/java/com/example/framework/
│   │   ├── pages/          # Page Objects (Locators & Actions)
│   │   │   ├── BasePage.java   # Common instructions (click, type, wait)
│   │   │   └── LoginPage.java  # Page-specific implementation
│   │   └── utils/          # Utilities
│   │       └── DriverManager.java # Singleton WebDriver management
│   └── test/java/com/example/framework/
│       └── tests/          # Test Classes
│           ├── BaseTest.java   # Setup (@BeforeMethod) & Teardown (@AfterMethod)
│           └── LoginTest.java  # Actual test cases
```

## 🛠️ Key Components

### 1. Page Object Model (POM)
- **Concept:** Each web page is represented by a Java class.
- **Benefit:** Separates test logic from page details (locators). If a UI element changes, you only update the Page class, not every test.
- **Example:** `LoginPage.java` contains the username/password fields and the `login()` method.

### 2. DriverManager
- **Pattern:** Thread-safe Singleton/Factory.
- **Function:** Handles browser initialization (Chrome, Firefox, Edge) using `WebDriverManager`. This avoids manually downloading driver executables (like `chromedriver.exe`).
- **File:** `src/main/java/com/example/framework/utils/DriverManager.java`

### 3. BaseTest
- **Function:** Automatically sets up the browser before each test (`@BeforeMethod`) and closes it after (`@AfterMethod`).
- **Usage:** All test classes (like `LoginTest`) extend `BaseTest`.

## 🚀 How to Run Tests

### Prerequisites
- Java 11 or higher
- Maven installed (`mvn -v` to check)

### Command Line
Run all tests using Maven:
```bash
mvn test
```

### Running Specific Groups
**Smoke Tests:**
```bash
mvn test -Dgroups="smoke"
```

**Regression Tests:**
```bash
mvn test -Dgroups="regression"
```

**Using TestNG Suite XML:**
```bash
mvn test -DsuiteXmlFile=testng.xml
```

This will:
1. Compile the code.
2. Download dependencies (Selenium, TestNG, etc.).
3. Execute tests defined in `src/test/java`.

## 📝 Adding New Tests
1. **Create a Page Object:** Add a new class in `pages` package extending `BasePage`. Define locators and methods.
2. **Create a Test Class:** Add a new class in `tests` package extending `BaseTest`.
3. **Write Test Method:** Use `@Test` annotation and call methods from your Page Object.
