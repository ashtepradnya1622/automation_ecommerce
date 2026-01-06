package tests;

import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Product_page;
import pages.Search_page;
import pages.ShoppingCartpage;
import pages.Signin_page;
import utils.ListenerLogic;
@Listeners(ListenerLogic.class)
public class Product_shoe_addtocartandremove extends BaseTest {

  @Test
  public void addshoecart() throws InterruptedException
  {
	  Signin_page signpage=new Signin_page(driver);
		signpage.signinwithvaliduser();
		
		Search_page searchpage=new Search_page(driver);
		searchpage.searchinput("shoe"+Keys.ENTER);
		
		Product_page products=new Product_page(driver);
		products.selectproduct();
		products.addtocart();
		
		ShoppingCartpage shoppingpage=new ShoppingCartpage(driver);
		Assert.assertEquals(shoppingpage.addedtocartlbl.getText(),"Added to cart");
		
		
		shoppingpage.cartclick();
		shoppingpage.verifyCartcount();
		

		
		
		
	  
	  
  }
  
}
