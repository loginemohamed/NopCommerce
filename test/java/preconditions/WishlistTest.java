package preconditions;

import Core.WebDriverFactory;
import pages.WishlistPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class WishlistTest {
    private WebDriver driver;
    private WishlistPage wishlistPage;

    @BeforeMethod
    @Parameters("browser")
    public void setup(@Optional("chrome") String browser) {
        driver = WebDriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        wishlistPage = new WishlistPage(driver);
    }

    @Test(dataProvider = "productData")
    public void testAddProductToWishlist(String productName) {
        wishlistPage.searchProduct(productName);
        wishlistPage.addToWishlist(productName);
        wishlistPage.openWishlist();

        Assert.assertTrue(
                wishlistPage.validateWishlist(productName),
                "Product not found in wishlist: " + productName
        );
    }

    @DataProvider(name = "productData")
    public Object[][] productData() {
        return new Object[][]{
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

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
