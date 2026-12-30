package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObject.LoginPage;

public class Steps {

    public WebDriver driver;
    public LoginPage loginPage;


    @Given("User Launch Chrome Browser")
    public void user_launch_chrome_browser(){
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
    }
    @When("User opens URL {string}")
    public void user_opens_url(String url){
        driver.get(url);
    }
    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String email, String password){
        loginPage.setUsername(email);
        loginPage.setPassword(password);
    }
    @When("Click on Login")
    public void click_on_login(){
        loginPage.clickLogin();
    }
    @Then("Page Title should be {string}")
    public void page_title_should_be(String title){
       if(driver.getPageSource().contains("Login was unsuccessful.")){
           driver.close();
           Assert.assertTrue(false);
       }else{
           Assert.assertEquals(title,driver.getTitle());
       }
    }
    @When("User click on Log out link")
    public void user_click_on_log_out_link(){
        loginPage.clickLogout();
    }
    @When("Close Browser")
    public void close_browser(){
        driver.close();
    }

}
