package Practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class SoftAssertionPractice {
	@Test
	public void strictLevelComparisionSoftAssertion() {
		String expectedFood="Benne Dosa";
		String actualFood="Benn Dosa";
		System.out.println("stirct level soft assertion starts");
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualFood,expectedFood);
		System.out.println("stirct level soft assertion ends");
		s.assertFalse(actualFood.contains(expectedFood));
		s.assertAll();	
	}
	
	@Test
	public void containsLevelComparissionSoftAssertion() {
		String expectedMovie="avatar";
		String actualMovie="avatar 3";
		System.out.println("contains level soft assertion starts");
		SoftAssert s=new SoftAssert();
		s.assertTrue(actualMovie.contains(expectedMovie));
		System.out.println("contains level soft assertion ends");
		s.assertAll();		
	}
}
