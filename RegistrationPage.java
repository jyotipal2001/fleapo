package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
	private WebDriver driver;
	private By firstName = By.xpath("//input[@name='firstname']");
	private By lastName = By.xpath("//input[@name='lastname']");
	private By email = By.xpath("//input[@name='email']");
	//private By telephone = By.id("input-telephone");
	private By password = By.xpath("//input[@name='password']");
	private By privacy = By.xpath("//input[@type='checkbox' and @name='agree']");
	private By continueBtn = By.xpath("//button[text()='Continue' and @class='btn btn-primary']");


	public RegistrationPage(WebDriver driver) {
	this.driver = driver;
	}


	public void register(String fn, String ln, String mail, String pwd) {
	driver.findElement(firstName).sendKeys(fn);
	driver.findElement(lastName).sendKeys(ln);
	driver.findElement(email).sendKeys(mail);
	//driver.findElement(telephone).sendKeys("9999999999");
	driver.findElement(password).sendKeys(pwd);
	if (!driver.findElement(privacy).isSelected()) {
	driver.findElement(privacy).click();
	}
	driver.findElement(continueBtn).click();
	}
}
