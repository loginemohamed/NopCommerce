package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewsletterPage {
    private WebDriver driver;

    private By emailField = By.id("newsletter-email");
    private By subscribeButton = By.id("newsletter-subscribe-button");
    private By resultMessage = By.id("newsletter-result-block");

    public NewsletterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void subscribe(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(subscribeButton).click();
    }

    public String getResultMessage() {
        return driver.findElement(resultMessage).getText();
    }
}
