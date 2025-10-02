package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ComparePage {
    private WebDriver driver;

    public ComparePage(WebDriver driver) {
        this.driver = driver;
    }
    public void addToCompare(String productName) {
        driver.findElement(By.linkText(productName)).click();
        driver.findElement(By.cssSelector("button.add-to-compare-list-button")).click();
    }
    // 🔹 Search for a product
    public void searchProduct(String productName) {
        WebElement searchBox = driver.findElement(By.id("small-searchterms"));
        searchBox.clear();
        searchBox.sendKeys(productName);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    public void searchAndAddToCompare(String productName) {
        searchProduct(productName);
        driver.findElement(By.linkText(productName)).click();
        driver.findElement(By.cssSelector("button.add-to-compare-list-button")).click();
    }

    public void openComparePage() {
        driver.findElement(By.linkText("product comparison")).click();
    }

    public boolean validateComparison(String productName) {
        return driver.findElements(
                By.xpath("//table[@class='compare-products-table']//a[text()='" + productName + "']")
        ).size() > 0;
    }

    public boolean validateCompare(String product1, String product2) {
        return validateComparison(product1) && validateComparison(product2);
    }
}
