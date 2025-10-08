package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;
import com.hy.test.BaseTest;

import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

	    @Test
	    public void verifyCheckoutProcess() {
	        CheckoutPage checkout = new CheckoutPage(driver);
	        checkout.proceedToCheckout();
	        checkout.enterBillingDetails("Jyoti", "Pal", "123 Main Street", "Delhi", "110001");
	        checkout.clickContinueBilling();
	        checkout.clickContinueDelivery();
	        checkout.clickContinueShipping();
	        checkout.acceptTermsAndContinue();
	        checkout.confirmOrder();
	        //Assert.assertTrue(checkout.getSuccessMessage().contains("Your order has been placed"), "Checkout failed!");
	    }
}
