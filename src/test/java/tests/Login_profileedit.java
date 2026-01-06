package tests;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Signin_page;
import utils.Commonutils;
import utils.ListenerLogic;


@Listeners(ListenerLogic.class)
public class Login_profileedit extends BaseTest
{
	
	
	
	@Test
public void profileedit() throws InterruptedException
{
     	
		Commonutils util=new Commonutils(driver);
		
	
	Signin_page signpage=new Signin_page(driver);
	signpage.signinwithvaliduser();
	//BaseTest.accountandlist();
	Thread.sleep(3000);
	util.hoverover(signpage.Accountlist);
	signpage.manageprofile.click();
	signpage.viewprofile.click();
	signpage.profilepage.isDisplayed();
	Thread.sleep(3000);
	//BaseTest.scroll(signpage.interest1);
	signpage.interest1.click();
	signpage.save.click();
	driver.navigate().refresh();
	signpage.selectedinterst.isDisplayed();
	
}
}
