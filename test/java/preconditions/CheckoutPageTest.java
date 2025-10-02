package preconditions;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;
import Core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ExcelUtil;

import java.time.Duration;
import java.util.Arrays;

public class CheckoutPageTest extends RegisterPreconditionTest {

    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() {
        String excelPath = "src/test/java/resources/Sheet1.xlsx";
        String sheetName = "Sheet1";
        Object[][] data = ExcelUtil.getExcelData(excelPath, sheetName);
        System.out.println("Data from Excel: " + Arrays.deepToString(data));
        return data;
    }

    @Test(dataProvider = "checkoutData")
    public void testCheckoutProcess(String productName) {
        try {
            HomePage homePage = new HomePage(driver);
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);
            CheckoutPage checkoutPage = new CheckoutPage(driver);

            driver.get("https://demo.nopcommerce.com/");

            System.out.println("Searching for product: " + productName);
            homePage.searchForProduct(productName);
            homePage.openProductFromResults(productName);

            System.out.println("Adding product to cart: " + productName);
            productPage.addProductToCart();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.elementToBeClickable((By.className("close"))));
            driver.findElement(By.className("close")).click();
            homePage.goToCart();


            boolean isInCart = cartPage.isProductInCart(productName);
            Assert.assertTrue(isInCart, "Product not found in cart: " + productName);
            System.out.println("Product found in cart: " + productName);

            try {
                driver.findElement(By.className("ui-corner-all"));
            }catch (Exception e){

                wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("termsofservice")));
            }

            cartPage.proceedToCheckout();

            checkoutPage.completeCheckout();

            Assert.assertTrue(checkoutPage.isOrderConfirmed(), "Checkout failed for: " + productName);
            System.out.println("🎉 Checkout successful for: " + productName);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail(" Test failed for product: " + productName + " due to error: " + e.getMessage());
        }
    }
}
