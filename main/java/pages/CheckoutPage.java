package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private final By firstNameInput = By.id("BillingNewAddress_FirstName");
    private final By lastNameInput = By.id("BillingNewAddress_LastName");
    private final By emailInput = By.id("BillingNewAddress_Email");
    private final By countryDropdown = By.id("BillingNewAddress_CountryId");
    private final By cityInput = By.id("BillingNewAddress_City");
    private final By addressInput = By.id("BillingNewAddress_Address1");
    private final By zipInput = By.id("BillingNewAddress_ZipPostalCode");
    private final By phoneInput = By.id("BillingNewAddress_PhoneNumber");
    private final By continueButton = By.className("new-address-next-step-button");//s
    private final By shippingMethodContinueButton = By.className("shipping-method-next-step-button");
    private final By paymentMethodContinueButton = By.className("payment-method-next-step-button");
    private final By paymentInfoContinueButton = By.className("payment-info-next-step-button");
    private final By confirmOrderButton = By.className("confirm-order-next-step-button");

    private final By orderConfirmationMessage = By.cssSelector(".section.order-completed .title");

    public void fillBillingDetails() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys("TestFirst");
            driver.findElement(countryDropdown).sendKeys("United States");
            driver.findElement(cityInput).sendKeys("TestCity");
            driver.findElement(addressInput).sendKeys("123 Test Street");
            driver.findElement(zipInput).sendKeys("12345");
            driver.findElement(phoneInput).sendKeys("1234567890");
            driver.findElement(continueButton).click();
        }catch (Exception e){
            driver.findElement(continueButton).click();
        }
    }

    public void completeCheckout() throws InterruptedException {
        fillBillingDetails();

        wait.until(ExpectedConditions.elementToBeClickable(shippingMethodContinueButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodContinueButton)).click();


        wait.until(ExpectedConditions.elementToBeClickable(paymentInfoContinueButton)).click();

        Thread.sleep(50000);

        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton)).click();
    }

    public boolean isOrderConfirmed() {
        try {
            WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationMessage));
            return confirmation.getText().contains("Your order has been successfully processed!");
        } catch (Exception e) {
            return false;
        }
    }
}
