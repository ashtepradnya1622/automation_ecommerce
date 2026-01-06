package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Search_page;
import pages.Signin_page;
import utils.ListenerLogic;
@Listeners(ListenerLogic.class)
public class SearchDropdown extends BaseTest {
	@Test
	public void selectDropdownelement() throws InterruptedException {
	Signin_page signpage=new Signin_page(driver);
	signpage.signinwithvaliduser();
	
	Search_page searchpage=new Search_page(driver);
	searchpage.searchinput("shirt");
	searchpage.dropDownelementselect("shirts for woman");
	
	}

}
