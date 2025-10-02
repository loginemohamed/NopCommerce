package preconditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class HomePageTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/"); // ✅ nopCommerce demo site
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider(name = "positiveSearchProducts")
    public Object[][] getPositiveProducts() {
        return new Object[][]{
                {"Build your own computer"},
                {"Digital Storm VANQUISH Custom Performance PC"},
                {"Lenovo IdeaCentre"},
                {"Apple MacBook Pro"},
                {"Asus Laptop"},
                {"Samsung Premium Ultrabook"},
                {"Lenovo Thinkpad Carbon Laptop"},
                {"HP Spectre XT Pro UltraBook"},
                {"Microsoft Windows OS"},
                {"Sound Forge Pro (recurring)"}
        };
    }

    @DataProvider(name = "negativeSearchProducts")
    public Object[][] getNegativeProducts() {
        return new Object[][]{
                {"XYZ Laptop"},
                {"12345"},
                {"Nonexistent Product"},
                {"@@@###"},
                {"Nokia 3310"},
                {"Fake iPhone 99"},
                {"Alienware Super PC"},
                {"Impossible Gadget"},
                {"qwertyuiopasdfgh"}
        };
    }


    @Test(dataProvider = "positiveSearchProducts")
    public void testPositiveSearch(String expectedProduct) {
        WebElement searchBox = driver.findElement(By.id("small-searchterms"));
        searchBox.clear();
        searchBox.sendKeys(expectedProduct);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-grid")));

        WebElement searchResults = driver.findElement(By.cssSelector(".product-grid"));
        String resultsText = searchResults.getText();

        Assert.assertTrue(
                resultsText.toLowerCase().contains(expectedProduct.toLowerCase()),
                "Search failed! Expected product containing: " + expectedProduct + " but got: " + resultsText
        );
    }
    @Test(dataProvider = "negativeSearchProducts")
    public void testNegativeSearch(String invalidSearch) {
        WebElement searchBox = driver.findElement(By.id("small-searchterms"));
        searchBox.clear();
        searchBox.sendKeys(invalidSearch);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search-results")));

        WebElement noResultsMessage = driver.findElement(By.cssSelector(".no-result"));
        String messageText = noResultsMessage.getText();

        Assert.assertTrue(
                messageText.contains("No products were found"),
                "Negative search failed! Expected 'No products were found' but got: " + messageText
        );
    }
}