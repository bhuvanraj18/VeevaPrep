package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import pages.NavigationPage;
import static java.lang.Thread.sleep;

public class NavigationTest {
    WebDriver driver;
    JavascriptExecutor executor;
    public NavigationTest(WebDriver driver,JavascriptExecutor executor){
        this.driver = driver;
        this.executor = executor;
    }
    public void navigationHome() throws InterruptedException {
        NavigationPage navPage = new NavigationPage(driver,executor);
        sleep(2000);
//        navPage.navMyMaya();
        navPage.navOwlCode();
        sleep(2000);
    }

}
