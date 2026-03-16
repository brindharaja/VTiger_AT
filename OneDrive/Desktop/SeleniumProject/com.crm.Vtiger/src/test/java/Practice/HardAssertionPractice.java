package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {
	@Test
	public void strictLevelHardAssertion() {
		 String expectedCity = "chennai";
		 String actualCity = "china"; 
		 System.out.println("Strict level hard assertion starts");
		 Assert.assertEquals(actualCity, expectedCity);
		 System.out.println("Strict level hard assertion ends");
	}
	@Test
	public void containsLevelHardAssertion() {
	    String expectedName = "Brindha";
	    String actualName = "Bindu";
	    System.out.println("Contains level Hard assertion starts");
	    Assert.assertTrue(actualName.contains(expectedName));
	    Assert.assertEquals(actualName.contains(expectedName), true);
	    System.out.println("Contains level Hard assertion ends");
	}
}
