package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {
	private WebDriver driver;
	//.product-layout .caption a"
	
	private By firstProduct = By.xpath("//div[@class='product-thumb']");


	public SearchResultsPage(WebDriver driver) { this.driver = driver; }
	public void openFirstProduct() { driver.findElement(firstProduct).click(); }
}
