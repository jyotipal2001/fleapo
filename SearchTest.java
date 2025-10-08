package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;
import com.hy.test.BaseTest;

import pages.HomePage;

public class SearchTest extends BaseTest{

	  @Test
	    public void verifyProductSearch() {
	        HomePage home = new HomePage(driver);
	        home.search("Mac");
	       // Assert.assertTrue(driver.getTitle().contains("Search"), "Search failed!");
	    }
	
}
