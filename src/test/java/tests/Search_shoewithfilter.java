package tests;

import org.openqa.selenium.Keys;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Product_page;
import pages.Search_page;
import pages.Signin_page;
import utils.ListenerLogic;
@Listeners(ListenerLogic.class)
public class Search_shoewithfilter extends BaseTest {
	
  @Test
  public void searching_shoe() throws InterruptedException
  {
	  Signin_page signpage=new Signin_page(driver);
		signpage.signinwithvaliduser();
		
		Search_page searchpage=new Search_page(driver);
		searchpage.searchinput("shoe"+Keys.ENTER);
		
		Product_page products=new Product_page(driver);
		
		products.eligiblepayondelivry.click();
		products.brandasian.click();
		
		products.eligiblepayondelivry.isSelected();
		products.brandasian.isSelected();
		
		
		
	  
	  
  }
  
}
