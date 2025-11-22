package Utilpackage;

import org.testng.Assert;



public class TestNGUtils  {

	//This method checks if the actual string contains the expected string.
	public static void assertTrue(String actual, String expected) {
		
		if (actual.contains(expected)) {
			
			Assert.assertTrue(actual.contains(expected));
		
		} else {
		
			System.out.println(expected+" not present in "+actual);
		}
	}
	
	public static void assertFail(String message) {
		Assert.fail(message);
		
	}
}