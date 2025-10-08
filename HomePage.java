package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
//	 private WebDriver driver;
//	    private By searchBox = By.xpath("//input[@class='form-control form-control-lg' and @name='search']");
//	    private By searchBtn = By.xpath("//button[@class='btn btn-light btn-lg']");
//
//	    public HomePage(WebDriver driver) { this.driver = driver; }
//
//	    public void search(String text) {
//	        driver.findElement(searchBox).clear();
//	        driver.findElement(searchBox).sendKeys(text);
//	        driver.findElement(searchBtn).click();
//	    }
//
//	    public void goToRegister() {
//	        driver.findElement(By.linkText("Register")).click();
//	    }
	    
	
	private WebDriver driver;
	private By myAccount = By.xpath("//span[text()='My Account']");
	private By registerLink = By.xpath("//a[text()='Register']");
	private By loginLink = By.xpath("//a[text()='Login']");
	private By searchBox = By.xpath("//input[@class='form-control form-control-lg' and @name='search']");
	private By searchBtn = By.xpath("//button[@class='btn btn-light btn-lg']");


	public HomePage(WebDriver driver) {
	this.driver = driver;
	}
	

	public void openMyAccount() {
	driver.findElement(myAccount).click();
	}


	public void goToRegister() {
	openMyAccount();
	driver.findElement(registerLink).click();
	}


	public void goToLogin() {
	openMyAccount();
	driver.findElement(loginLink).click();
	}


	public void search(String text) {
	driver.findElement(searchBox).clear();
	driver.findElement(searchBox).sendKeys(text);
	driver.findElement(searchBtn).click();
	}
	    
	    
}
