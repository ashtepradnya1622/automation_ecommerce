package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Search_page {
	WebDriver driver;

	public Search_page(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	public void searchinput(String input) {
		searchbox.sendKeys(input);
	}

	public void dropDownelementselect(String e) {

		int count = options.size();

		System.out.println(count);
		for (int i = 0; i < count; i++) {

			WebElement list = options.get(i);
			if (list.getText().equals(e)) {
				list.click();

				
			} else {

				System.out.println("Suggestion does not match"+list.getText());
				
				break;

			}

//			String name= list.getText();
//			
//		System.out.println(name);

		}

	}

	@FindBy(id = "twotabsearchtextbox")
	WebElement searchbox;

	@FindBy(css = "div.s-suggestion")
	List<WebElement> options;

}
