package Testpackage;


import org.testng.annotations.Test;

import Basepackage.BasePage;
import Pagespackage.LoginPage;
import Utilpackage.CommonUtils;
import Utilpackage.TestNGUtils;


public class TestLoginPage extends BasePage{
	
//----------------Page class objects Implementations---------
	LoginPage loginPage = new LoginPage();
	
	
	@Test(description="verify LoginPage")
	public void verifyLoginPage() throws Exception {
			
	loginPage.login();
	
	TestNGUtils.assertTrue(CommonUtils.getElementText(loginPage.getWelcomePage()),"Welcome selenium");
	System.out.println("verified");
	
	}
	
}
