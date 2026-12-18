package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.time.Duration;

public class BaseClass {
        protected WebDriver driver;

        @BeforeMethod
        public void setUp(Object[] testData) {
                beforeDriverSetup(testData);

                ConfigReader.loadProperties();

                String browser = ConfigReader.getProperty("browser");
                String url = ConfigReader.getProperty("url");

                driver = DriverFactory.getDriver(browser);

                driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
                driver.get(url);
        }

        protected void beforeDriverSetup(Object[] testData) {
        }

        @AfterMethod(alwaysRun = true)
        public void tearDown() {
                WebDriver currentDriver = driver;
                driver = null;
                if (currentDriver != null) {
                        currentDriver.quit();
                }
        }
}
