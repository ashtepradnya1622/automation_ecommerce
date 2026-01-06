package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signin_page {
	WebDriver driver;
	public Signin_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	public void signinwithvaliduser() throws InterruptedException 
	{
		Accountlist.click();
		Thread.sleep(3000);
		username.sendKeys("shewalegn@gmail.com");
		submit.click();
		pass.sendKeys("Ganesh@123");
		submit.click();
		Hellouser.isDisplayed();
		
	}
	public void un() {
		username.sendKeys("shewalegn@gmail.com");
		submit.click();
	}
	public void pass() {
		pass.sendKeys("Ganesh@123");
		submit.click();
	}
	public void accountandlist() {
		Accountlist.click();
	}
	@FindBy(xpath="//span[contains(text(),'Account & Lists')]")
	public WebElement Accountlist;
	
	@FindBy(xpath="//span[contains(text(),'Sign in')]")
	public WebElement SignIn;
	
	@FindBy(xpath="//button[.='Manage Profiles']")
	public WebElement manageprofile;
	
	@FindBy(xpath="//a[.='View']")
	public WebElement viewprofile;
	
	@FindBy(xpath="(//div[@class=\"primary desktop\"])[1]")
	public WebElement profilepage;
	
	
	@FindBy(xpath="(//button[@class=\"pill-container \"])[1]")
	public WebElement interest1;
	
	@FindBy(xpath="(//button[@class=\"a-button-text\"])[1]")
	public WebElement save;
	
	@FindBy(xpath="//button[@class=\"pill-container selected\"]")
	public WebElement selectedinterst;
	
	
	
	
	
	@FindBy(id="ap_email_login")
	public WebElement username;
	
	@FindBy(xpath="//input[@type='submit']")
	public WebElement submit;
	
	@FindBy(xpath="//span[.='Hello, ganesh']")
	WebElement Hellouser;
	
	@FindBy(css="h1[class^='a-size-medium']")
	public WebElement newusertext;
	
	@FindBy(id="ap_customer_name")
	public WebElement lastname;
	
	@FindBy(id="ap_phone_number")
	public WebElement phonenum;
	
	@FindBy(id="ap_password")
	public WebElement pass;
	
	@FindBy(xpath="//div[contains(text(),'Your password is incorrect')]")
	public WebElement passwrong;
	
	@FindBy(xpath="//div[starts-with(@class, 'a-alert-content') and contains(text(),'Enter your name')]")
	public WebElement blankalertmsg;
	
	
	
	
	
	

}
