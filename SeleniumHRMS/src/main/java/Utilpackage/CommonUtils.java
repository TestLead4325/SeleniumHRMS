package Utilpackage;

import java.io.FileInputStream;

import java.io.IOException;

import java.time.Duration;

import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;




public class CommonUtils {

	public static WebDriverWait wait;
	public static Properties config;
	public static WebDriver driver;
	public static FileInputStream fis;
	public static final String configFilePath = "\\src\\test\\resources\\config.properties";

	// -------------------- Properties Implementations ----------------------

	// this method loads the application's configuration settings from a properties
	// file.
	public static void readPropertiesFile() throws Exception {

		try {

			// Access the config.properties file into working environment

			fis = new FileInputStream("D:\\Sainath\\Selenium_Java\\Selenium_Java\\latest_POM\\coreHRMS\\src\\test\\resources\\config.properties");

			// create the memory space for that config.properties file

			config = new Properties();

			// store config.properties file in an memory space

			config.load(fis);

		} catch (Exception e) {
			TestNGUtils.assertFail(e.getMessage());
		}
	}

//The method launches a specified web browser and navigates to a URL.	
	public static void launchBrowserAndNavigateToApp() {

		try {
		
			String broswerName =  config.getProperty("browser");//firefox
			  
		      
			if (broswerName.equals("chrome")) {

				driver = new ChromeDriver();
				driver.manage().window().maximize();
			} else if (broswerName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
				driver.manage().window().maximize();
			} else if (broswerName.equalsIgnoreCase("edge")) {

				driver = new EdgeDriver();
				driver.manage().window().maximize();
			} else {
				System.out.println("Unable to launch the browser");
			}

			driver.get(config.getProperty("url"));

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	
	
	
	
	
	// ---------------------- Selenium Implementations -------------------------

		// method locates a web element on the page.
		public static WebElement findElement(By by) {
			
			WebElement element=null;
			
			try {
				
				 element = driver.findElement(by);
				
			}catch(Exception e)
			{
				TestNGUtils.assertFail(e.getMessage());
			}
			return element;
			
		}
		
		// The method is used to delete all the text in a web element (like a text box
				// or input field).
		public static void clearWholeText(By by) throws Exception {
			try {
						
				driver.findElement(by).clear();

			} catch (Exception e) {
				TestNGUtils.assertFail(e.getMessage());
			}
		}

		// it clears any existing text from the web element before entering the new
				// value. This method enters the value into the input field.
		public static void enterValue(By by, String value, boolean eClear) {
			try {
				
				findElement(by).sendKeys(value);

			} catch (Exception e) 
			{
				TestNGUtils.assertFail(e.getMessage());
			}
		}
		


		// method clicks on a web element
		public static void clickElement(By by) {
			try {

				findElement(by).click();

			} catch (Exception e) {
				TestNGUtils.assertFail(e.getMessage());
			}
		}

		
		// The method retrieves the title of the current browser window.
		public static String getWindowTitle() {
			String title = null;
			try {
				title = driver.getTitle();
			} catch (Exception e) {
				TestNGUtils.assertFail(e.getMessage());
			}
			return title;
		}
		// method retrieves the visible text from a web element.
		public static String getElementText(By by) {
			String text=null;
			try {

				text = findElement(by).getText();//	
				

			} catch (Exception e) {
				TestNGUtils.assertFail(e.getMessage());
			}
			return text;
		}
		// method retrieves the URL of the current web page.
		public static String getCurrentPageUrl() {
			String url = null;
			try {
				url = driver.getCurrentUrl();
			} catch (Exception e) {
				TestNGUtils.assertFail(e.getMessage());
			}
			return url;
		}

			}
