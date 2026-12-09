package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {
    @Test
    public void loginTest(){
    LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        Assert.assertTrue(
                loginPage.getMessage().contains("You logged into a secure area!"),
                "Valid login failed"
        );
    }
    @Test
    public void invalidLoginTest(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.invalidLogin();
        Assert.assertTrue(
                loginPage.getMessage().contains("Your username is invalid!"),
                "Invalid login test failed"
        );

    }
}
