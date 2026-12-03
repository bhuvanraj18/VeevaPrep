package tests;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

public class LoginTest{
    public static void main(String[] args) throws InterruptedException{
    WebDriver driver = new ChromeDriver();
    JavascriptExecutor executor=(JavascriptExecutor) driver;
    driver.get("https://maya.adityauniversity.in/");
    driver.manage().window().maximize();

        Thread.sleep(2000);
        LoginPage loginPage = new LoginPage(driver,executor);
    driver.findElement(By.xpath("//a[.='Login']")).click();

        Thread.sleep(2000);
    String userId = "23A91A1231";
    String userPassword ="bhuvanraj@2005";

    loginPage.username(userId);
    loginPage.password(userPassword);
    loginPage.login();

    Thread.sleep(3000);
//    driver.quit();
    }
}
