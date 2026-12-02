
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static java.lang.Thread.sleep;
public class Hover {
    public static void main(String[] args) throws InterruptedException {

    WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/hovers");

        Actions action = new Actions(driver);
        WebElement image = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/img"));
        action.moveToElement(image).perform();

        sleep(3000);


        driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/a")).click();

        sleep(3000);

        driver.quit();
    }
}
