package pages;
import java.util.*;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.lang.Thread.sleep;

public class LoginPage {
    WebDriver driver;
    JavascriptExecutor executor;
    public LoginPage(WebDriver driver,JavascriptExecutor executor) {
        this.driver = driver;
        this.executor = executor;
    }
    By un=By.xpath("//*[@id=\"main-wrapper\"]/section/div/div/div/div/div/form/div[1]/input");
    By pass=By.xpath("//*[@id=\"main-wrapper\"]/section/div/div/div/div/div/form/div[2]/input");
    By sig=By.xpath("//*[@id=\"main-wrapper\"]/section/div/div/div/div/div/form/div[3]/button");

    public void username(String name) throws InterruptedException {
        sleep(2000);
        driver.findElement(un).sendKeys(name);
    }
    public void password(String passw) throws InterruptedException {
        sleep(2000);
        driver.findElement(pass).sendKeys(passw);
    }
    public void login() throws InterruptedException {
        sleep(2000);
        executor.executeScript("window.scrollBy(0,200)");
        sleep(2000);
        driver.findElement(sig).click();
    }
}
