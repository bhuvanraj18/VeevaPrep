package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserSteps {
    WebDriver driver;
    @Before
    @Given("I launch the browser")
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("I open the website with URL")
    public void openURL() {
        driver.get("https://www.google.com");
    }

    @Then("The website title should be Google")
    public void checkTitle() {
        driver.getTitle().equals("Google");
    }

    @Then("The Website URL should contain google")
    public void checkURL() {
        driver.getCurrentUrl().equals("https://www.google.com");
    }

    @Then("User refresh the page")
    public void refreshPage() {
        driver.navigate().refresh();
    }

    @Then("The website should be displayed")
    public void checkDisplayed() {
        driver.navigate().to("https://www.google.com");
    }

    @Then("User navigate Back")
    public void navigateBack() {
        driver.navigate().back();
    }

    @After
    @Then("Website should open successfully")
    public void closeBrowser() {
        driver.close();
    }
}
