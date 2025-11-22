package seleniumJavaTest;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Login_Test {
	
	void logintest()
	{
		FirefoxDriver driver=new FirefoxDriver();
		driver.get("https://www.kosmiktechnologies.com/seleniumLiveProject/kosmik-hms/");
		
		driver.findElement(By.name("username")).sendKeys("kosmik");
		driver.findElement(By.name("password")).sendKeys("kosmik");
		driver.findElement(By.name("submit")).click();
		
		String title=driver.getTitle();
		System.out.println("Title of the webpage:"+title);
		
		//----------------Verification code-------------------------
		if(title.equals("Master Page"))
		{
			System.out.println("title verified successfully");
		}else
		{
			System.out.println("title not verified successfully");
		}
		
		driver.findElement(By.xpath("/html/body/div[2]/div/h3/a")).click();
		System.out.println(" Logout successful");
	}
	public static void main(String[] args) {

		Login_Test login=new Login_Test();
		login.logintest();	
	}
}

	
	


