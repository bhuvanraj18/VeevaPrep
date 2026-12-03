package pages;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import static java.lang.Thread.sleep;

public class NavigationPage {
    WebDriver driver;
    JavascriptExecutor executor;
    public NavigationPage(WebDriver driver, JavascriptExecutor executor) {
        this.driver = driver;
        this.executor = executor;
    }
    By owlCode = By.xpath("//a[text()='Owl Code']");

    public void navOwlCode() throws InterruptedException {
        sleep(2000);
        driver.findElement(owlCode).click();
    }
}
