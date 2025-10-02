package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By quantityInput = By.cssSelector("input.qty-input");
    private By addToCartButton = By.cssSelector("button.add-to-cart-button");
    private By successBar = By.cssSelector(".bar-notification.success");
    private By errorMessage = By.cssSelector(".message-error");
    private By shoppingCartLink = By.cssSelector("a[href='/cart']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void goToProductPage(String productSlug) {
        driver.get("https://demo.nopcommerce.com/" + productSlug);
    }

    public void addProductToCart() {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
            button.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(successBar));

            System.out.println(" Product successfully added to cart!");


        } catch (TimeoutException e) {
            System.out.println(" Add to Cart button not found for this product.");
            throw e;
        }
    }

    public void addProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        List<WebElement> qtyBoxes = driver.findElements(By.cssSelector("input.qty-input"));
        if (!qtyBoxes.isEmpty()) {
            WebElement qtyInput = wait.until(ExpectedConditions.visibilityOf(qtyBoxes.get(0)));
            qtyInput.clear();
            qtyInput.sendKeys("1");
        }

        WebElement addToCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button.add-to-cart-button"))
        );
        addToCartButton.click();
    }

    public boolean isProductAddedSuccessfully() {
        try {
            return driver.findElement(successBar).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void goToCart() {
        driver.findElement(shoppingCartLink).click();
    }
}
