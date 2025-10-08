package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	private By email = By.xpath("//input[@name='email' and @id='input-email']");
	private By password = By.xpath("//input[@name='password' and @id='input-password']");
	private By loginBtn = By.xpath("//button[text()='Login']");


	public LoginPage(WebDriver driver) { this.driver = driver; }


	public void login(String mail, String pwd) {
	driver.findElement(email).clear();
	driver.findElement(email).sendKeys(mail);
	driver.findElement(password).clear();
	driver.findElement(password).sendKeys(pwd);
	driver.findElement(loginBtn).click();
	}
}
