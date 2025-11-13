import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class FormTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void fillAndSubmitForm() throws InterruptedException {
        driver.get("https://demoqa.com/automation-practice-form");

        ((JavascriptExecutor) driver).executeScript(
                "document.getElementById('fixedban')?.remove(); document.querySelector('footer')?.remove();");

        driver.findElement(By.id("firstName")).sendKeys("Teimuraz");
        driver.findElement(By.id("lastName")).sendKeys("Bibilashvili");
        driver.findElement(By.id("userEmail")).sendKeys("temuka@example.com");

        WebElement genderMale = driver.findElement(By.xpath("//label[text()='Male']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", genderMale);

        driver.findElement(By.id("userNumber")).sendKeys("555123456");

        driver.findElement(By.id("dateOfBirthInput")).click();
        new Select(driver.findElement(By.className("react-datepicker__month-select"))).selectByVisibleText("May");
        new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText("2002");
        driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day') and text()='10']")).click();

        WebElement subject = driver.findElement(By.id("subjectsInput"));
        subject.sendKeys("Maths");
        subject.sendKeys(Keys.ENTER);

        driver.findElement(By.xpath("//label[text()='Sports']")).click();

        driver.findElement(By.id("currentAddress")).sendKeys("Tbilisi, Georgia");

        WebElement submitButton = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));

        WebElement modal = driver.findElement(By.cssSelector(".modal-content"));
        Assert.assertTrue(modal.isDisplayed(), "Popup should be displayed after form submission");

        String modalText = modal.getText();
        Assert.assertTrue(modalText.contains("Teimuraz Bibilashvili"), "Name not found in popup");
        Assert.assertTrue(modalText.contains("temuka@example.com"), "Email not found in popup");
        Assert.assertTrue(modalText.contains("Male"), "Gender not found in popup");
        Assert.assertTrue(modalText.contains("555123456"), "Mobile not found in popup");
        Assert.assertTrue(modalText.contains("Maths"), "Subject not found in popup");
        Assert.assertTrue(modalText.contains("Sports"), "Hobby not found in popup");

        driver.findElement(By.id("closeLargeModal")).click();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
