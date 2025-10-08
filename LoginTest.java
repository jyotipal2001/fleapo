package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;
import com.hy.test.BaseTest;

import pages.LoginPage;

public class LoginTest extends BaseTest{

	
	  @Test
	    public void verifyUserLogin() {
	        LoginPage login = new LoginPage(driver);
	        //login.openLoginPage();
	        login.login("existinguser@gmail.com", "Test@123");
	        //Assert.assertTrue(driver.getTitle().contains("My Account"), "Login failed!");
	    }
}
