package preconditions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.ProductPage;
import utils.CSVUtil;

import java.time.Duration;
import java.util.List;

public class ProductPageTest {

    WebDriver driver;

    String filePath = "C:\\Users\\Logy Mohamed\\IdeaProjects\\NopCommerce\\src\\test\\java\\resources\\Products.csv";

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
    }

    @DataProvider(name = "productData")
    public Object[][] getProductData() {
        List<String[]> data = CSVUtil.readCSV(filePath);
        Object[][] products = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            products[i][0] = data.get(i)[0];
        }
        return products;
    }

    @Test(dataProvider = "productData")
    public void testAddProductToCart(String productName) {
        System.out.println("🔍 Searching for product: " + productName);

        try {
            driver.findElement(org.openqa.selenium.By.id("small-searchterms")).clear();
            driver.findElement(org.openqa.selenium.By.id("small-searchterms")).sendKeys(productName);
            driver.findElement(org.openqa.selenium.By.cssSelector("button.search-box-button")).click();

            driver.findElement(org.openqa.selenium.By.linkText(productName)).click();

            ProductPage productPage = new ProductPage(driver);
            productPage.addProduct();

            String successMessage = driver.findElement(org.openqa.selenium.By.cssSelector("p.content")).getText();
            Assert.assertTrue(successMessage.contains("The product has been added"), "Add to cart failed for: " + productName);

            System.out.println("Added product to cart successfully: " + productName);

        } catch (Exception e) {
            System.out.println("⚠️ Error while adding product: " + productName);
            e.printStackTrace();
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
