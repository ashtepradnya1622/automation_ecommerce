package tests;

import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Product_page;
import pages.Search_page;
import pages.Signin_page;
import utils.ListenerLogic;
@Listeners(ListenerLogic.class)
public class Search_shoe extends BaseTest {

  @Test
  public void searchingz_shoe() throws InterruptedException
  {
	  Signin_page signpage=new Signin_page(driver);
		signpage.signinwithvaliduser();
		
		Search_page searchpage=new Search_page(driver);
		searchpage.searchinput("shoe"+Keys.ENTER);
		
		Product_page products=new Product_page(driver);
		products.selectproduct();
		
//		String amzfashion=products.amazonfashion.getText();
//		Assert.assertEquals(amzfashion,"Amazon Fashion");
		
		//String productprice=products.productprice.getText();
		
		//Assert.assertEquals(productprice,"799");
		
		String productdetaillabel=products.productdetaillabel.getText();
		Assert.assertEquals(productdetaillabel,"Product details");
		System.out.println(productdetaillabel);
		
		System.out.println(products.productdetails.getText());
		System.out.println(products.productdescriptionlabel.getText());
		//Reporter.log(productdetaillabel);
		//System.out.println(products.productdescription.getText());
		
		products.customerreview.isDisplayed();
		products.review();
		System.out.println(products.customersays.getText());
		Assert.assertEquals(products.customersays.getText(),"Customers say");
		
		
		
	  
	  
  }
  
}
