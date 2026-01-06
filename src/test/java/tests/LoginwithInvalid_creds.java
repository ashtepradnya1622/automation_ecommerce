package tests;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Signin_page;
import utils.ListenerLogic;
@Listeners(ListenerLogic.class)
public class LoginwithInvalid_creds extends BaseTest
{
	
	@Test
public void loginwithvalidcredential() throws InterruptedException
{
	Signin_page signpage=new Signin_page(driver);
	signpage.accountandlist();
	signpage.un();
	signpage.pass.sendKeys("ganesh123");
	signpage.submit.click();
	signpage.passwrong.isDisplayed();
}
}
