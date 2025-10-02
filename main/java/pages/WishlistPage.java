package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WishlistPage {
    WebDriver driver;

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(By.id("small-searchterms")).clear();
        driver.findElement(By.id("small-searchterms")).sendKeys(productName);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // click product link
        driver.findElement(By.linkText(productName)).click();
    }

    public void addToWishlist(String productName) {
        driver.findElement(By.cssSelector(".add-to-wishlist-button")).click();
        System.out.println("✅ Added to wishlist: " + productName);
    }

    public void openWishlist() {
        driver.findElement(By.cssSelector(".ico-wishlist")).click();
    }

    public boolean validateWishlist(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement wishlistTable = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".wishlist-content"))
        );

        boolean found = wishlistTable.getText().contains(productName);

        if (found) {
            System.out.println(" Wishlist contains: " + productName);
        } else {
            System.out.println("Wishlist does NOT contain: " + productName);
        }

        return found;
    }
}
