package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import base.BaseTest;

public class Commonutils extends BaseTest {
	
	public Commonutils(WebDriver driver) {
		this.driver=driver;
		
	}
	public  void hoverover(WebElement e) {
		Actions action=new Actions(driver);
		action.moveToElement(e).perform();
	}
	public  void scroll(WebElement a) {
		Actions action=new Actions(driver);
		action.scrollToElement(a).perform();
	}
	
	
	

}
