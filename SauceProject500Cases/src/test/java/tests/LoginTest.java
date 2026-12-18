package tests;
import listeners.TestListener;
import org.testng.annotations.Listeners;
import base.BaseClass;
import dataProviders.LoginDataProvider;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.LoginPage;

@Listeners(TestListener.class)
public class LoginTest extends BaseClass {

    @Override
    protected void beforeDriverSetup(Object[] testData) {
        String expectedResult = (String) testData[5];
        if (!isLoginScenario(expectedResult)) {
            throw new SkipException(
                    testData[0] + " requires a workflow outside this login test"
            );
        }
    }
    @Test(dataProvider = "loginData",
            dataProviderClass = LoginDataProvider.class)
    public void loginTest(
            String testCaseID,
            String scenario,
            String description,
            String username,
            String password,
            String expectedResult,
            String expectedMessage,
            String testType,
            String priority) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (expectedResult.equalsIgnoreCase("Login Successful")) {
            Assert.assertTrue(
                    loginPage.isLoggedIn(),
                    testCaseID + " - Successful login should show the logged-in user"
            );
        } else {
            Assert.assertTrue(
                    loginPage.isLoginFormDisplayed(),
                    testCaseID + " - Invalid credentials should remain on the login page"
            );
        }
    }

    private boolean isLoginScenario(String expectedResult) {
        return expectedResult.equalsIgnoreCase("Login Successful")
                || expectedResult.equalsIgnoreCase("Login Failed")
                || expectedResult.equalsIgnoreCase("Login Blocked");
    }
}