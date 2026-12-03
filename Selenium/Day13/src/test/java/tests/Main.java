package tests;
import org.openqa.selenium.JavascriptExecutor;
import tests.LoginTest;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.lang.Thread.sleep;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        JavascriptExecutor executor=(JavascriptExecutor) driver;
        driver.get("https://maya.adityauniversity.in/");
        driver.manage().window().maximize();

        LoginTest loginTest = new LoginTest(driver,executor);
        loginTest.loginTesting();
        sleep(2000);

        NavigationTest navigationTest = new NavigationTest(driver,executor);
        navigationTest.navigationHome();
        sleep(2000);

        AssesmentTest assesmentTest = new AssesmentTest(driver,executor);
        assesmentTest.AssessmentNav();

    }
}
