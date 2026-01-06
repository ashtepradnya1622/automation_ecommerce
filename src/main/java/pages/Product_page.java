package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_page {
	WebDriver driver;
	public Product_page(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public  void selectproduct() {
		products.click();
	}
	public  void filterproduct() {
		filter.click();
	}
	public  void review() {
		reviewes.click();
	}
	public  void addtocart() {
		addtocartbtn.click();
	}
	
	
	@FindBy(xpath="//a[@class=\"a-link-normal s-no-outline\"]")
	WebElement products;
	
	@FindBy(id="s-all-filters-announce")
	WebElement filter;
	
	@FindBy(xpath="//span[.=\"Eligible for Pay On Delivery\"]")
	 public WebElement eligiblepayondelivry;
	
	@FindBy(xpath="//span[@class='a-list-item']/a/span[.='ASIAN']")
	public WebElement brandasian;
	
	@FindBy(xpath="//i[@class=\"a-icon a-icon-close\"]")
	public WebElement closefilter;
	
	@FindBy(xpath="//a[@class=\"nav-a nav-hasImage\"]")
	public WebElement amazonfashion;
	
	@FindBy(xpath="(//span[@class=\"a-price-whole\"])[1]")
	public WebElement productprice;
	
	@FindBy(xpath="//*[.=\" Product details \"]")
	public WebElement productdetaillabel;
	
	@FindBy(xpath="//div[@id='detailBullets_feature_div']")
	public WebElement productdetails;
	
	@FindBy(xpath="//*[contains(text(),'Product Description')]")
	public WebElement productdescriptionlabel;
	
	@FindBy(xpath="//div[@id='productDescription']")
	public WebElement productdescription;
	
	@FindBy(xpath="//span[.=' Customer Reviews: ']")
	public WebElement customerreview;
	
	@FindBy(id="acrCustomerReviewText")
	public WebElement reviewes;
	
	@FindBy(xpath="//h3[.='Customers say']")
	public WebElement customersays;
	
	@FindBy(id="add-to-cart-button")
	public WebElement addtocartbtn;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
