package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @DataProvider(name="loginData")
    public Object[][] getLoginData(){
        return new Object[][] {
                {"tomsmith", "SuperSecretPassword!", true},
                {"wronguser", "wrongpassword", false},
                {" "," ",false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean success){
    LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username,password);
        String actualMessage = loginPage.getMessage();
        if(success){
            Assert.assertTrue(
                    actualMessage.contains("You logged into a secure area!"),
                    "Valid login failed"
            );
        }else{
            Assert.assertTrue(
                    actualMessage.contains("Your username is invalid!"),
                    "Invalid login test failed"
            );
        }
    }
}
