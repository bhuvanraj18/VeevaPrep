package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import static java.lang.Thread.sleep;

public class AssessmentPage {
    WebDriver driver;
    JavascriptExecutor executor;
    public AssessmentPage(WebDriver driver, JavascriptExecutor executor) {
        this.driver = driver;
        this.executor = executor;
    }
    By assessment = By.xpath("//a[text()='Assessments']");

    public void navAssessment() throws InterruptedException {
        driver.findElement(assessment).click();
    }
}
