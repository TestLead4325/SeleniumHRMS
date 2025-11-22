 package Basepackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import Utilpackage.CommonUtils;



public class BasePage {
	WebDriver driver;
	
	@BeforeTest
	public void setup() throws Exception {
		
		CommonUtils.readPropertiesFile();
		
		CommonUtils.launchBrowserAndNavigateToApp();
	}
	
	@AfterTest
	public void close() throws Exception {
		
	//driver.quit();
		
	}
	
}