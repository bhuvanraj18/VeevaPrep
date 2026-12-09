
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ConfigReader;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    By username = By.id("username");
    By password = By.id("password");
    By loginButton = By.className("radius");
    By message = By.id("flash");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void login() {
        enterUsername(ConfigReader.getProperties().getProperty("username"));
        enterPassword(ConfigReader.getProperties().getProperty("password"));
        clickLoginButton();
    }

    public void invalidLogin() {
        enterUsername(ConfigReader.getProperties().getProperty("invalidUsername"));
        enterPassword(ConfigReader.getProperties().getProperty("invalidPassword"));
        clickLoginButton();
    }

    public String getMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(message)
        ).getText();
    }
}
