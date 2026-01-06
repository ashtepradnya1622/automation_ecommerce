package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ShoppingCartpage {
	WebDriver driver;
	public ShoppingCartpage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public void cartclick() {
		cart.click();
	}
	public void goToCart() {
		goToCart.click();
	}
	
	public void deletefirstitem() {
		delete1.click();
	}
	public void verifyCartcount() {
	String cartcountvalue=cartcount.getText();
	System.out.println(cartcountvalue);
	WebElement cartCounts=cartcount;
	int previouscount=Integer.parseInt(cartCounts.getText());
	Assert.assertTrue(previouscount > 0, "Cart count should be greater than 0");
	delete1.click();
	int newCount=Integer.parseInt(cartCounts.getText());
	Assert.assertTrue(newCount<previouscount, "new count is decresed by one from previous count");
	
	}
	
	
	
	
	
	
	
	@FindBy(xpath="//h1[contains(text(),'Added to cart')]")
	public WebElement addedtocartlbl;
	
	@FindBy(xpath="//i[@class=\"a-icon a-icon-close\"]")
	public WebElement closefilter;
	
	@FindBy(id="nav-cart-count-container")
	public WebElement cart;
	
	@FindBy(xpath="//*[contains(text(),'Go to Cart')]")
	public WebElement goToCart;
	
	@FindBy(xpath="(//input[@value=\"Delete\"])[1]")
	public WebElement delete1;
	
	@FindBy(id="nav-cart-count")
	public WebElement cartcount;
	
	
	
}
