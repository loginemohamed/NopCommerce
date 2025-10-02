package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBox = By.id("small-searchterms");
    private By searchButton = By.cssSelector("button[type='submit'][class*='search-box-button']");
    private By productItem = By.cssSelector("div.product-item");
    private By noResultMsg = By.cssSelector("div.no-result");

    private By shoppingCartLink = By.cssSelector("a.ico-cart");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void open() {
        driver.get("https://demo.nopcommerce.com/");
    }

    public void search(String keyword) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.clear();
        box.sendKeys(keyword);
        driver.findElement(searchButton).click();
    }

    public String getSearchResultText() {
        try {
            Alert alert = driver.switchTo().alert();
            String text = alert.getText();
            alert.accept();
            return text;
        } catch (NoAlertPresentException ignored) {
        }

        try {
            WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(productItem));
            return product.getText();
        } catch (TimeoutException ignored) {
        }


        try {
            WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(noResultMsg));
            return msg.getText();
        } catch (TimeoutException e) {
            return "Unknown result";
        }
    }

    public void searchProduct(String productName) {
        WebElement searchBox = driver.findElement(By.id("small-searchterms"));
        searchBox.clear();
        searchBox.sendKeys(productName);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    public void searchForProduct(String productName) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    public void openProductFromResults(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(productName)));


            WebElement productLink = driver.findElement(By.linkText(productName));
            productLink.click();

        } catch (StaleElementReferenceException e) {
            System.out.println(" Stale element detected, retrying click on: " + productName);

            WebElement productLink = driver.findElement(By.linkText(productName));
            productLink.click();
        } catch (Exception ex) {
            System.out.println("Failed to click product: " + productName);
            ex.printStackTrace();
        }
    }

    public void goToCart() {
        WebElement cartLink = wait.until(ExpectedConditions.elementToBeClickable(shoppingCartLink));
        cartLink.click();
        System.out.println("🛒 Navigated to the shopping cart page");
    }
}
