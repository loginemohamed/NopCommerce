package preconditions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.CSVUtil;

import java.util.List;

public class CartPageTest{

    private WebDriver driver;
    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");

        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    public void testAddProductToCart() {

        String filePath = "C:\\Users\\Logy Mohamed\\IdeaProjects\\NopCommerce\\src\\test\\java\\resources\\CartProducts.csv";
        List<String[]> products = CSVUtil.readCSV(filePath);

        for (String[] product : products) {
            String productName = product[0].trim();


            if (productName == null || productName.trim().isEmpty()) {
                System.out.println("Skipping empty product name in test data.");
                continue;
            }

            System.out.println("Searching for product: " + productName);

            homePage.searchForProduct(productName);
            homePage.openProductFromResults(productName);

            productPage.addProductToCart();

            productPage.goToCart();

            Assert.assertTrue(cartPage.isProductInCart(productName),
                    "Product not found in cart: " + productName);

            System.out.println("Product successfully added to cart: " + productName);

            driver.get("https://demo.nopcommerce.com/");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
