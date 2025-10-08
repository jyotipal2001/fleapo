package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;
import com.hy.test.BaseTest;

import pages.ProductPage;

public class AddToCartTest extends BaseTest{

    @Test
    public void verifyAddToCartFunctionality() {
        ProductPage product = new ProductPage(driver);
       // product.openMacProductPage();
        product.addToCart();
        //String confirmation = product.getSuccessMessage();
       // Assert.assertTrue(confirmation.contains("Success"), "Add to cart failed!");
    }
}


