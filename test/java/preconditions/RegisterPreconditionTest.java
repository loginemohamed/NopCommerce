package preconditions;

import Core.BaseTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegisterPreconditionTest {

    protected WebDriver driver;
    private WebDriverWait wait;
    private final String baseUrl = "https://demo.nopcommerce.com";


    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @BeforeTest
    public void registerNewUser() {
        setUp();
        driver.get(baseUrl + "/register");

        // Wait for and fill in registration fields
        WebElement firstName = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("FirstName")));
        firstName.sendKeys("John");

        driver.findElement(By.id("LastName")).sendKeys("Doe");

        String email = "john.doe" + System.currentTimeMillis() + "@example.com";
        driver.findElement(By.id("Email")).sendKeys(email);

        driver.findElement(By.id("Password")).sendKeys("Test@1234");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test@1234");

        driver.findElement(By.id("register-button")).click();

        WebElement successMsg = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("div.result")));
        Assert.assertTrue(successMsg.getText().contains("completed"),
                "Registration failed. Message: " + successMsg.getText());
    }

//    @AfterClass
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}
