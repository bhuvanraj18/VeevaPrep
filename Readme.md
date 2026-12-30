# VeevaPrep

A Java automation practice repository covering Selenium WebDriver, TestNG, Cucumber, Page Object Model, data-driven testing, Maven, Apache POI, ExtentReports, Java fundamentals, and a static AWS EC2 demo site.

## Repository Overview

| Area | Description |
|---|---|
| `Classes&Objects/` | Java classes, objects, collections, calculator methods, Scanner input, encapsulation, and a Singleton/connection pool example |
| `Selenium/` | Day-based Selenium and TestNG exercises, from setup and locators through waits, alerts, frames, windows, POM, assertions, and grouping |
| `DemoProject1/` | Maven TestNG login automation using Selenium, POM, a data provider, configuration, explicit waits, and an `ITestListener` |
| `SauceProject500Cases/` | TestNG login automation framework using Excel data, configuration properties, Apache POI, WebDriverManager, ExtentReports, and TestNG listeners |
| `Cucumber/` | Cucumber/JUnit BDD examples for browser navigation and nopCommerce login |
| `AWS ubuntu/` | Static frontend demo prepared for deployment on an AWS EC2 Ubuntu instance |

## Technology Stack

- Java 17, 22, and 25 in separate modules
- Selenium WebDriver
- TestNG
- Cucumber 7.20.1
- JUnit 4
- Maven
- WebDriverManager
- Apache POI
- ExtentReports
- IntelliJ IDEA
- Google Chrome

Exact dependency versions vary by module and are defined in each Maven `pom.xml`.

## Project Structure

```text
VeevaPrep/
├── Classes&Objects/
│   ├── Calculator.java
│   └── SingleTon/
├── Selenium/
│   ├── DAY1/ through DAY9/
│   ├── Day10,11/
│   ├── Day12/
│   ├── Day13/
│   ├── Day14-TestNG/
│   └── Day15-Grouping/
├── DemoProject1/
│   ├── pom.xml
│   ├── testng.xml
│   └── src/
├── SauceProject500Cases/
│   ├── pom.xml
│   ├── testng.xml
│   ├── reports/
│   └── src/
├── Cucumber/
│   ├── Cucumber-Day1/
│   └── Cucumber_Login/
└── AWS ubuntu/
    ├── index.html
    ├── css/
    ├── js/
    ├── img/
    └── webfonts/
```

## Java and Object-Oriented Programming

`Classes&Objects/` contains standalone Java examples:

- `main()` methods and program entry points
- Calculator operations
- Classes and objects
- Methods and parameters
- `ArrayList` and collections
- `Scanner` input
- `switch` statements
- Encapsulation
- Singleton pattern
- Double-checked locking
- Thread-safe instance creation
- A database connection pool model

## Selenium Revision Schedule

| Folder | Practiced concepts |
|---|---|
| `Selenium/DAY1/` | Manual testing, automation testing, test scenarios and cases, JDK, IDE setup |
| `Selenium/DAY2/` | Java `main()` method |
| `Selenium/DAY3/` | Maven and Selenium WebDriver setup |
| `Selenium/DAY4/` | Navigation, clicks, `sendKeys()`, scrolling, fixed waits, and browser cleanup |
| `Selenium/DAY5/` | Chrome, Firefox, and Edge setup |
| `Selenium/DAY6/` | Eight locator types and CSS selectors |
| `Selenium/DAY7/` | XPath attributes, text, indexes, and `contains()` |
| `Selenium/DAY8/` | Locator practice and JavaScript element highlighting |
| `Selenium/DAY9/` | Dropdowns, implicit wait, explicit wait, fluent wait, polling, and wait differences |
| `Selenium/Day10,11/` | Alerts, prompts, frames, nested frames, window handles, and window switching |
| `Selenium/Day12/` | Mouse hover with `Actions` |
| `Selenium/Day13/` | Page Object Model with login, navigation, and assessment pages |
| `Selenium/Day14-TestNG/` | TestNG lifecycle annotations, parameters, assertions, soft assertions, and suite XML |
| `Selenium/Day15-Grouping/` | TestNG grouping and suite organization |

## Selenium and Testing Concepts

The repository includes examples for:

- Browser setup and WebDriverManager
- `get()`, `navigate()`, `maximize()`, `close()`, and `quit()`
- Locators: `id`, `name`, `className`, `tagName`, link text, partial link text, XPath, and CSS
- Dropdowns with `Select`
- Mouse hover with `Actions`
- JavaScript scrolling and element highlighting
- Alerts and prompts
- Frames and nested frames
- Browser tabs and window handles
- `Thread.sleep()`, implicit waits, explicit waits, fluent waits, and `ExpectedConditions`
- Page Object Model
- TestNG annotations and suite lifecycle
- Hard and soft assertions
- Test groups and parameterized tests
- `@DataProvider`
- Test listeners
- Browser setup and teardown
- External configuration and Excel test data

## Maven Modules

### DemoProject1

`DemoProject1` demonstrates a compact Selenium/TestNG framework.

- Java 22
- Selenium 4.52.0
- TestNG 7.11.0
- WebDriverManager 5.9.2
- `BaseClass` manages Chrome setup and teardown
- `LoginPage` implements the Page Object Model
- `LoginTest` uses a data provider for valid, invalid, and blank credentials
- `TestListener` handles TestNG test events
- `config.properties` stores the login URL

Run it from the repository:

```powershell
cd DemoProject1
mvn test
```

Run the suite XML explicitly:

```powershell
mvn test -DsuiteXmlFile=testng.xml
```

### SauceProject500Cases

`SauceProject500Cases` demonstrates a larger data-driven login test framework.

- Java 22
- Selenium 4.27.0
- TestNG 7.11.0
- WebDriverManager 5.9.2
- Apache POI 5.4.1
- ExtentReports 5.1.2
- Chrome driver factory and configuration reader
- Reusable waits and page classes
- Excel workbook: `src/test/resources/testdata/LoginTestData.xlsx`
- Test suite: `testng.xml`
- Login report: `reports/LoginReport.html`

Run it from the repository:

```powershell
cd SauceProject500Cases
mvn test
```

Test data is read from the `LoginData` worksheet. Placeholder values can be resolved by `TestDataResolver` using values in `config.properties`.

### Cucumber

#### Cucumber-Day1

A browser behavior example using Cucumber, JUnit, Selenium, and Cucumber hooks.

- Java 17
- Selenium 4.54.0
- Cucumber 7.20.1
- JUnit 4.13.2
- ExtentReports 5.1.2
- Feature file: `src/test/resources/feature/login.feature`
- Runner: `src/test/java/runners/TestRunner.java`

The runner is configured with `dryRun = true` and a Windows absolute feature path. Replace the path with a portable relative path before use on another machine.

Run it with:

```powershell
cd Cucumber\Cucumber-Day1
mvn test
```

#### Cucumber_Login

A nopCommerce login example implemented with Cucumber, JUnit, Selenium, and a page object.

- Java 25
- Selenium 4.54.0
- Cucumber 7.20.1
- JUnit 4.13.2
- Feature file: `src/test/resources/features/login.feature`
- Page object: `src/test/java/pageObject/LoginPage.java`
- Steps: `src/test/java/stepDefinitions/Steps.java`

Run it with:

```powershell
cd Cucumber\Cucumber_Login
mvn test
```

## Static AWS Demo

`AWS ubuntu/` contains a static restaurant website with HTML, CSS, JavaScript, images, and web fonts. The existing local README describes it as a demo deployed on an AWS EC2 Ubuntu instance.

Preview it locally using a static server or open `index.html` in a browser.

Example with Python:

```powershell
cd "AWS ubuntu"
python -m http.server 8000
```

Then open `http://localhost:8000`.

## Prerequisites

- JDK 17, 22, or 25, depending on the module
- Apache Maven
- Google Chrome
- Microsoft Edge or Firefox for applicable Selenium examples
- IntelliJ IDEA or another Java IDE
- Internet access for Maven dependencies and browser-based test sites

Verify local tools:

```powershell
java -version
javac -version
mvn -version
```

## Getting Started

Clone the repository:

```powershell
git clone https://github.com/bhuvanraj18/VeevaPrep.git
cd VeevaPrep
```

Open the repository in IntelliJ IDEA, or open an individual Maven module as a separate project.

## Running Standalone Selenium Examples

Classes in `Selenium/DAY2/` through `Selenium/Day15-Grouping/` may be standalone Java programs or IDE TestNG examples rather than a single root Maven project.

- Locate the Java class containing `main()` or `@Test`
- Use the module's `pom.xml` when Maven dependencies are provided
- Run standalone programs from IntelliJ IDEA
- Run Maven modules with `mvn test` from their directory
- Run TestNG suite XML files through IntelliJ or Maven TestNG configuration

## Generated and IDE Files

The repository ignores compiled Java output and IDE metadata:

- `*.class`
- `out/`
- `target/`
- `.idea/`
- `*.iml`

Generated `target/` and `out/` folders should not be treated as source code.

## Learning Notes

Additional notes are stored in:

- `Selenium/DAY1/Readme.md`
- `Selenium/DAY6/Readme.md`
- `Selenium/DAY9/WaitDifference.md`
- `AWS ubuntu/Readme.md`

## Author

Bhuvan Raj
