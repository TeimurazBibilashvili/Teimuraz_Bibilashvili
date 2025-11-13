import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AlertTests {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    public void testAlertWithTextbox() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();

        driver.findElement(By.xpath("//button[contains(text(),'demonstrate the prompt box')]")).click();

        Alert alert = driver.switchTo().alert();
        String name = "Teimuraz Bibilashvili";
        alert.sendKeys(name);
        alert.accept();

        WebElement result = driver.findElement(By.id("demo1"));
        Assert.assertTrue(result.getText().contains(name), "Alert result does not contain entered name");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
