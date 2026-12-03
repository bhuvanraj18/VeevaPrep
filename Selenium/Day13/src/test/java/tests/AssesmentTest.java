package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import pages.AssessmentPage;
public class AssesmentTest {
    WebDriver driver;
    JavascriptExecutor executor;
    public AssesmentTest(WebDriver driver, JavascriptExecutor executor) {
        this.driver = driver;
        this.executor = executor;
    }
    public void AssessmentNav() throws  InterruptedException {
    AssessmentPage assesPage = new AssessmentPage(driver, executor);
    assesPage.navAssessment();
    }

}
