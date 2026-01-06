package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerLogic implements ITestListener {
	
	public static WebDriver driver;
	

	

	@Override
	public void onTestSuccess(ITestResult result) {
//		 driver = BaseTest.getDriver();
		ITestListener.super.onTestSuccess(result);
		
		TakesScreenshot sc=(TakesScreenshot) driver;
		File source=sc.getScreenshotAs(OutputType.FILE);
		
		File dest=new File("C:\\Users\\Ganesh\\eclipse-workspace\\amazon\\ExecutionReport\\ScreenShots\\pass\\ganesh.png");
		
		try {
			FileHandler.copy(source, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
		Reporter.log("Test case fail by -listners");
		TakesScreenshot sc=(TakesScreenshot) driver;
		File source=sc.getScreenshotAs(OutputType.FILE);
		
		File dest=new File("C:\\Users\\Ganesh\\eclipse-workspace\\amazon\\ExecutionReport\\ScreenShots\\fal\\ganesh.png");
		
		try {
			FileHandler.copy(source, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	}


