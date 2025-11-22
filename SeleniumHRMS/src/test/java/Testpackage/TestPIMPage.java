package Testpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Basepackage.BasePage;
import Pagespackage.LoginPage;
import Pagespackage.PIMPage;
import Utilpackage.CommonUtils;
import Utilpackage.TestNGUtils;



public class TestPIMPage extends BasePage {

	// ----------------Page class objects Implementations---------

	LoginPage loginPage = new LoginPage();

	PIMPage pimPage = new PIMPage();

	@Test(description = "Verify that an employee can be added successfully", enabled = true, priority = 0)
	public void addEmployeeThenVeify() throws Exception {
	
		// Log in to the application using the login page method

		loginPage.login();

	

		// Assert that the welcome message contains "Welcome selenium"
		TestNGUtils.assertTrue(CommonUtils.getElementText(loginPage.getWelcomePage()), "Welcome selenium");

		// Move the mouse to the PIM (Personnel Information Management) element
		CommonUtils.moveToElement(PIMPage.getPim());

		CommonUtils.clickElement(PIMPage.getAddEmp());

		// Switch to the iframe where the employee form is located
		CommonUtils.switchToFrame(PIMPage.getFrame());

		// Enter the first name "Sai" into the first name field
		CommonUtils.enterValue(PIMPage.getFirstName(), "Pranav", true);

		// Enter the last name "P" into the last name field
		CommonUtils.enterValue(PIMPage.getLastName(), "Sai", true);

		// Click the "Save" button to add the new employee
		CommonUtils.clickElement(PIMPage.getSave());

		// Click the "Back" button to return to the previous page
		CommonUtils.clickElement(PIMPage.getBackButton());

		// Assert that the employee name displayed matches "Sai P"
		TestNGUtils.assertTrue(CommonUtils.getElementText(PIMPage.getEmpName()), "Pranav Sai");

	}

}
