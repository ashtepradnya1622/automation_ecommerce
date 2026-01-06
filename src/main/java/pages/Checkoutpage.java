package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Checkoutpage {
	WebDriver driver;
	public Checkoutpage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public void verifydelvrytopersonname() {
		String delevertopersonnamelable=delivryTopersonname.getText();
		String trimmedtext=delevertopersonnamelable.trim();
		Assert.assertEquals(trimmedtext, "Delivering to ganesh");
	}
	
	public void securecheckout() {
		secureCheckout.isDisplayed();
		secureCheckout.click();
		
	}
	public void couponTextbox(String a) {
		coupontextBox.sendKeys(a);
		
	}
	public void apply() {
		ApplyBtn.click();
	}
	public void amazonpayselect() {
		AmazonpaySelectBtn.click();
		AmazonpaySelectBtn.isSelected();
	}
	public void creditDebitSelect() {
		creditDebCardSelect.click();
		creditDebCardSelect.isSelected();
	}
	public void netbankingSelect() {
		netBanking.click();
		netBanking.isSelected();
	}
	
	@FindBy(id="deliver-to-customer-text")
	public WebElement delivryTopersonname;
	
	
	@FindBy(id="nav-checkout-title-header-text")
	public WebElement secureCheckout;
	
	
	@FindBy(id="pp-a958TN-105")
	public WebElement coupontextBox;
	
	
	@FindBy(id="pp-a958TN-106")
	public WebElement ApplyBtn;
	
	@FindBy(id="pp-a958TN-108")
	public WebElement AmazonpaySelectBtn;
	
	@FindBy(id="pp-a958TN-115")
	public WebElement creditDebCardSelect;
	
	@FindBy(id="pp-a958TN-121")
	public WebElement netBanking;
	
	@FindBy(xpath="(//span[@class='a-button-text a-declarative'])[1]")
	public WebElement chooseanoptionbtn;
	
	@FindBy(xpath="//div[@class=\"a-popover-wrapper\"]/div/ul/li")
	public List<WebElement> choosefromoptions;
	
	
	@FindBy(id="pp-a958TN-141")
	public WebElement otherUpiactions;
	
	
	
	
	
}
