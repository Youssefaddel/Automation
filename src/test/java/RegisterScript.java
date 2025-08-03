import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.qameta.allure.*;

public class RegisterScript {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
    }

    @Feature("Register Feature")
    @Severity(SeverityLevel.CRITICAL)
    @Description("This test verifies valid user registration")
    @Test
    public void RegTest() throws Exception {
        driver.findElement(By.className("ico-register")).click();
        Thread.sleep(1000);
        driver.findElement(By.className("female")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("FirstName")).sendKeys("Amira");
        Thread.sleep(1000);
        driver.findElement(By.id("LastName")).sendKeys("Ayman");
        Thread.sleep(1000);
        driver.findElement(By.id("Email")).sendKeys("amirayman161@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.id("Company")).sendKeys("ITQAN");
        Thread.sleep(1000);
        driver.findElement(By.id("Password")).sendKeys("123456");
        Thread.sleep(1000);
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
        Thread.sleep(1000);
        driver.findElement(By.id("register-button")).click();
        Thread.sleep(1000);

        String successMessage = driver.findElement(By.className("result")).getText();
        Assert.assertEquals(successMessage, "Your registration completed");

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

