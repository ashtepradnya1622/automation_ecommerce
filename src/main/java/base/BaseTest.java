package base;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utils.ListenerLogic;


public class BaseTest extends ListenerLogic {
	
	
     
	@Parameters("browser")
	@BeforeMethod
    public void setup(String browsername) {

		if(browsername.equals("chrome")) {

			driver = new ChromeDriver();
			
		}
		if(browsername.equals("edge")) {

			driver = new EdgeDriver();
			
		}
		


		
		driver.get("https://www.amazon.in/");
		 driver.manage().deleteAllCookies();
		driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			//driver.quit();
		}
	}

	
	
}
