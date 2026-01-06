package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Orderpage {
	WebDriver driver;
	public Orderpage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public void proceedTobuybtnclick() {
		proceedTobuy.click();
	}
	
	@FindBy(name="proceedToRetailCheckout")
	public WebElement proceedTobuy;
	
	
	
}
