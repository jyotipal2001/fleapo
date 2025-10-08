package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
    WebDriver driver;

    @FindBy(xpath = "//span[text()='Checkout']")
    WebElement checkoutBtn;

    @FindBy(xpath = "//input[@name='firstname']")
    WebElement firstName;

    @FindBy(xpath= "//input[@name='lastname']")
    WebElement lastName;

    @FindBy(xpath = "//input[@name='address_1']")
    WebElement address1;

    @FindBy(xpath = "//input[@name='city']")
    WebElement city;

    @FindBy(id = "//input[@name='postcode']")
    WebElement postcode;

    @FindBy(name = "country_id")
    WebElement countryDropdown;

    @FindBy(name= "zone_id")
    WebElement regionDropdown;

    @FindBy(id = "button-shipping-methods")
    WebElement continueBillingBtn;
    //box 
    @FindBy(xpath = "  //input[@type='radio' and @name='shipping_method']")
    WebElement continueBilling;

    @FindBy(xpath = "//button[@id='button-shipping-method']")
    WebElement continueBillingBtn1;

    @FindBy(id = "button-shipping-address")
    WebElement continueDeliveryBtn;

    @FindBy(id = "button-shipping-method")
    WebElement continueShippingBtn;

    @FindBy(name = "agree")
    WebElement termsCheckbox;

    @FindBy(id = "button-payment-method")
    WebElement continuePaymentBtn;

    @FindBy(xpath = "//button[@type='button' and @id='button-payment-methods']")
    WebElement confirmOrderBtn;

    @FindBy(xpath = "//h1[text()='Your order has been placed!']")
    WebElement orderSuccessMessage;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void proceedToCheckout() {
        checkoutBtn.click();
    }

    public void enterBillingDetails(String fname, String lname, String addr, String cityName, String code) {
        firstName.clear();
        firstName.sendKeys(fname);
        lastName.clear();
        lastName.sendKeys(lname);
        address1.clear();
        address1.sendKeys(addr);
        city.clear();
        city.sendKeys(cityName);
        postcode.clear();
        postcode.sendKeys(code);
    }

    public void clickContinueBilling() {
        continueBillingBtn.click();
    }

    public void clickContinueDelivery() {
        continueDeliveryBtn.click();
    }

    public void clickContinueShipping() {
        continueShippingBtn.click();
    }

    public void acceptTermsAndContinue() {
        termsCheckbox.click();
        continuePaymentBtn.click();
    }

    public void confirmOrder() {
        confirmOrderBtn.click();
    }

    public String getSuccessMessage() {
        return orderSuccessMessage.getText();
    }
}



