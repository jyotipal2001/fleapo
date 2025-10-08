package tests;



	
	
	import org.testng.Assert;
	import org.testng.annotations.Test;

import com.hy.test.BaseTest;

import pages.RegistrationPage;


	public class RegistrationTest extends BaseTest{

	    @Test
	    public void verifyUserRegistration() {
	        RegistrationPage reg = new RegistrationPage(driver);
	        
	        reg.register("Jyoti", "Pal", "jyoti" + System.currentTimeMillis() + "@gmail.com", "Test@123");
	        String expectedTitle = "Your Account Has Been Created!";
	        Assert.assertTrue(driver.getPageSource().contains(expectedTitle), "Registration failed!");
	    }
	
}
