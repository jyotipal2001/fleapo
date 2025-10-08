package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class CartPage {
private WebDriver driver;
private By cartBtn = By.xpath("//a[@title='Shopping Cart']");
//private By viewCart = By.linkText("View Cart");

//div[@id='shopping-cart']
private By removeBtn = By.xpath("(//button[@title='Remove'])[1]");


public CartPage(WebDriver driver) { this.driver = driver; }


public void openCartMenu() { driver.findElement(cartBtn).click(); }
//public void clickViewCart() { driver.findElement(viewCart).click(); }
public void removeFirstItem() { if (!driver.findElements(removeBtn).isEmpty()) driver.findElement(removeBtn).click(); }
}



