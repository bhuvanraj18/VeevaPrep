# VeevaPrep

VeevaPrep is a Java and Selenium practice repository for learning software testing and test automation fundamentals through small, day-by-day examples.

## Topics Covered

### Java and Object-Oriented Programming

- Java basics and `main()` methods
- Classes and objects
- Methods and method parameters
- Calculator operations using Java
- Scanner input and `switch` statements
- `ArrayList`
- Collections
- Encapsulation
- Singleton design pattern
- Double-checked locking and thread-safe instance creation
- Database connection pool implementation concept

### Software Testing Fundamentals

- Manual testing
- Automation testing
- Advantages and limitations of automation
- Test scenario
- Test case
- High-level and low-level test cases
- Test steps and expected results
- Requirements for Java automation testing
- Java JDK and IDE setup
- Selenium automation use cases

### Selenium WebDriver

- Maven project setup
- Selenium WebDriver architecture usage
- Chrome, Firefox, and Edge browser setup
- WebDriverManager
- Opening URLs with `get()`
- Maximizing browser windows
- Clicking elements
- Entering text with `sendKeys()`
- Reading element attributes
- Reading page titles and text
- Scrolling with `JavascriptExecutor`
- Closing tabs with `close()`
- Closing the browser session with `quit()`
- Handling `Thread.sleep()` as a fixed wait
- Element highlighting using `JavascriptExecutor`

### Selenium Locators

- `id`
- `name`
- `className`
- `tagName`
- `linkText`
- `partialLinkText`
- XPath
- CSS selectors
- Locator syntax: tag, attribute, and attribute value
- Attribute-based CSS selectors
- XPath attribute expressions
- XPath text matching
- XPath index matching
- XPath `contains()` usage
- Selecting elements with multiple matches

### Web Elements and Advanced Interactions

- Dropdown handling with Selenium `Select`
- Selecting dropdown values by visible text
- Selecting dropdown values by value
- Selecting dropdown values by index
- Mouse hover actions with `Actions`
- JavaScript scrolling
- Working with links and buttons
- JavaScript alerts
- Confirmation alerts
- Prompt alerts
- Accepting and dismissing alerts
- Sending text to prompt alerts
- Reading alert text
- Frames and nested frames
- Switching to a frame by name or context
- Switching to a parent frame
- Switching to the default page content
- Multiple browser windows
- `getWindowHandle()`
- `getWindowHandles()`
- Switching to a child window
- Switching back to the parent window

### Synchronization

- Fixed wait: `Thread.sleep()`
- Implicit wait
- Explicit wait with `WebDriverWait`
- Fluent wait
- Custom polling intervals
- Custom ignored exceptions
- `ExpectedConditions`
- Waiting for element visibility
- Waiting for an element to be clickable
- Waiting for login or page messages
- Differences between Selenium wait types

### Page Object Model

- Page classes
- Page locators
- Reusable page methods
- Login page actions
- Navigation page actions
- Assessment page actions
- Test classes calling page methods
- Selenium and JavaScript executor dependencies
- Page Object Model with test scripts

### TestNG

- TestNG setup in Maven
- `@Test`
- `@BeforeSuite`
- `@AfterSuite`
- `@BeforeTest`
- `@AfterTest`
- `@BeforeClass`
- `@AfterClass`
- `@BeforeMethod`
- `@AfterMethod`
- Test method execution
- Calculator test cases
- Arithmetic operations in tests
- TestNG parameters
- `@Parameters`
- Parameters in `testng.xml`
- Method inclusion in a Test suite
- Grouping practice structure
- Hard assert
- `Assert`
- Soft assert
- `SoftAssert`
- `assertEquals`
- `assertAll`
- Multiple validation of title, password, and messages
- `@DataProvider`
- Data-driven login tests
- Valid and invalid login data
- Blank login data

### TestNG Framework Support

- Test suite configuration in XML
- Test listeners
- `ITestListener`
- Test start notifications
- Test pass notifications
- Test failure notifications
- Test skipped notifications
- Browser setup and teardown in `BaseClass`
- `@BeforeMethod` browser setup
- `@AfterMethod` browser teardown
- Shared WebDriver lifecycle

### Configuration and Maven

- Maven `pom.xml`
- Project dependencies
- Selenium API dependencies
- Selenium browser driver dependencies
- Selenium support dependency
- TestNG dependencies
- WebDriverManager dependency
- Java compiler configuration
- Java 22 source and target configuration
- UTF-8 project encoding
- External configuration with `config.properties`
- Reading configuration using `ConfigReader`
- Login URL configuration

## Revision by Day

| Revision area | Folder or file | Topics practiced |
|---|---|---|
| Day 1 | `Selenium/DAY1/Readme.md` | Testing basics, manual testing, automation testing, test scenarios, test cases, JDK and IDE setup |
| Day 2 | `Selenium/DAY2/App.java` | Java `main()` method and basic program execution |
| Day 3 | `Selenium/DAY3/` | Selenium WebDriver setup and opening a website in Chrome |
| Day 4 | `Selenium/DAY4/` | WebDriverManager, navigation, element clicks, text input, JavaScript scrolling, fixed waits, and browser quit |
| Day 5 | `Selenium/DAY5/MultiBrowser.java` | Chrome, Firefox, and Edge automation |
| Day 6 | `Selenium/DAY6/Readme.md` | Locator syntax, eight Selenium locators, CSS selectors, simple and attribute selectors |
| Day 7 | `Selenium/DAY7/XPathCssDemo.java` | Attribute CSS selectors, XPath attributes, XPath text matching, and XPath indexes |
| Day 8 | `Selenium/DAY8/app(locaters).java` | All locator types and JavaScript-based element highlighting |
| Day 9 | `Selenium/DAY9/` | Dropdown handling, implicit wait, explicit wait, fluent wait, and wait differences |
| Day 10-11 | `Selenium/Day10,11/` | JavaScript alerts, confirmation and prompt alerts, frames, nested frames, parent and default frame switching, and window handling |
| Day 12 | `Selenium/Day12/` | Mouse hover with Selenium `Actions` |
| Day 13 | `Selenium/Day13/` | Page Object Model, login page, navigation page, assessment page, and reusable test scripts |
| Day 14 | `Selenium/Day14-TestNG/` | TestNG annotations, suite lifecycle, parameters, hard assertions, soft assertions, method inclusion, and TestNG XML |
| Day 15 | `Selenium/Day15-Grouping/` | TestNG grouping and suite organization practice |
| Java revision | `Classes&Objects/` | Java classes, objects, Scanner input, switch statements, collections, methods, and Singleton pattern |
| Framework demo | `DemoProject1/` | Maven, POM, TestNG base class, data providers, data-driven tests, configuration reader, explicit wait, assertions, and test listener |

## Project Structure

```text
VeevaPrep/
|-- Classes&Objects/
|   |-- Calculator.java
|   `-- SingleTon/
|-- Selenium/
|   |-- DAY1/
|   |-- DAY2/
|   |-- DAY3/
|   |-- DAY4/
|   |-- DAY5/
|   |-- DAY6/
|   |-- DAY7/
|   |-- DAY8/
|   |-- DAY9/
|   |-- Day10,11/
|   |-- Day12/
|   |-- Day13/
|   |-- Day14-TestNG/
|   `-- Day15-Grouping/
`-- DemoProject1/
    |-- pom.xml
    |-- testng.xml
    `-- src/
        |-- main/
        `-- test/
```

## Technology Stack

- Java 22
- Selenium WebDriver 4.52.0
- TestNG 7.11.0
- Maven
- WebDriverManager 5.9.2
- IntelliJ IDEA

## Prerequisites

- JDK 22
- Maven
- Chrome, Edge, or Firefox
- IntelliJ IDEA or another Java IDE

Verify the Java and Maven installations:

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

Open the repository in IntelliJ IDEA as a Java project or open individual Maven modules such as `DemoProject1`.

## Running the Demo Project

The main Maven demo is in `DemoProject1`. It tests the login page at `https://the-internet.herokuapp.com/login` using Selenium, TestNG, the Page Object Model, a data provider, and a TestNG listener.

```powershell
cd DemoProject1
mvn test
```

To run the suite with the project TestNG configuration:

```powershell
mvn test -DsuiteXmlFile=testng.xml
```

The configuration includes valid, invalid, and empty login scenarios.

## Running Other Examples

Each exercise is independent and may not have the same Maven setup. Open the relevant day or module in an IDE and run its Java `main` method or TestNG test.

- Run Selenium standalone examples from their Java classes.
- Run Maven examples with `mvn test` from the module directory.
- Run TestNG suites by locating the module's XML configuration, if one is provided.

## Learning Notes

Day-specific notes are available in several directories:

- `Selenium/DAY1/Readme.md`
- `Selenium/DAY6/Readme.md`
- `Selenium/DAY9/WaitDifference.md`

## Author

Bhuvan Raj
