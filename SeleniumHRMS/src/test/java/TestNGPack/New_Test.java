package TestNGPack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class New_Test {
	
	FirefoxDriver driver;
  @Test
  public void verifyTitleOfWebpage() {
	  driver.get("https://www.kosmiktechnologies.com/seleniumLiveProject/kosmik-hms/");
	  String title=driver.getTitle();
	  
	  System.out.println("Title of the webpage:"+title);
	  Assert.assertEquals(title,"Kosmik Hospital Management System");
	  //System.out.println("Verified");
  }
  @BeforeClass
  public void openBrowser() {
	  driver=new FirefoxDriver();  
  }
  @AfterClass
  public void closeBrowser() { 
	  driver.close();
  }
}
