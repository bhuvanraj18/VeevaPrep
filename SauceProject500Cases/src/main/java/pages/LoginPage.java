package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {
    private final WaitUtils wait;

    private final By username = By.xpath("//input[@data-qa='login-email']");
    private final By password = By.xpath("//input[@placeholder='Password']");
    private final By loginButton = By.xpath("//button[normalize-space()='Login']");
    private final By loggedInUser = By.xpath("//a[contains(normalize-space(.), 'Logged in as')]");

    public LoginPage(WebDriver driver) {
        this.wait = new WaitUtils(driver);
    }

    public void enterUsername(String usernameValue) {
        wait.waitForElementVisisble(username).sendKeys(usernameValue);
    }

    public void enterPassword(String passwordValue) {
        wait.waitForElementVisisble(password).sendKeys(passwordValue);
    }

    public void clickLoginButton() {
        wait.waitForElementClickable(loginButton).click();
    }

    public boolean isLoggedIn() {
        return wait.waitForElementVisisble(loggedInUser).isDisplayed();
    }

    public boolean isLoginFormDisplayed() {
        return wait.waitForElementVisisble(username).isDisplayed();
    }

    public void login(String usernameValue, String passwordValue) {
        enterUsername(usernameValue);
        enterPassword(passwordValue);
        clickLoginButton();
    }
}
