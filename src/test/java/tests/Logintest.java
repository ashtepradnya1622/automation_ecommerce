package tests;


import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Signin_page;
import utils.Commonutils;
import utils.ListenerLogic;

@Listeners(ListenerLogic.class)
public class Logintest extends BaseTest {
	
	
	
	
	@Test
	public  void loginnavigateamazon() throws InterruptedException {
		Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		Commonutils util=new Commonutils(driver);
		Signin_page signpage=new Signin_page(driver);
		util.hoverover(signpage.Accountlist);
		signpage.SignIn.click();
		signpage.username.sendKeys("shewalegns@gmail.com");
		signpage.submit.click();
		signpage.newusertext.isDisplayed();
		signpage.submit.click();
		Thread.sleep(2000);
		Assert.assertEquals(driver.getTitle(), "Amazon Registration");
		signpage.phonenum.sendKeys("9022756632");
		signpage.pass.sendKeys("Ganesh@1237877");
		signpage.submit.click();
		Thread.sleep(3000);
//		boolean alertdisplayed=signpage.blankalertmsg.isDisplayed();
//		System.out.println("Is allert messege visible ?"+alertdisplayed);
		Assert.assertTrue(signpage.blankalertmsg.isDisplayed(), "Assert messege not displayed");
		signpage.lastname.sendKeys("shewale");
		signpage.submit.click();
		
		
		
		
	}

}
