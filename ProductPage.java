package pages;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;


	public class ProductPage {
	private WebDriver driver;
	private By productName = By.xpath("(//div[@class='description']/h4)[1]");
	private By addToCart = By.xpath("//button[@aria-label='Add to Cart']");
	private By price = By.xpath("(//span[@class='price-new'])[1]");
	private By wishlist=By.xpath("(//button[@title='Add to Wish List'])[1]");
	


	public ProductPage(WebDriver driver) { this.driver = driver; }


	public String getName() { return driver.findElement(productName).getText(); }
	public String getPrice() { return driver.findElement(price).getText(); }
	public void addToCart() { driver.findElement(addToCart).click(); }
}
