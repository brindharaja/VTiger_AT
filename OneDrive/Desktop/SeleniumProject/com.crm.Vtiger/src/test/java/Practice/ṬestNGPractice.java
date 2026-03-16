package Practice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(GenericUtility.ListenersImplementation.class)
public class ṬestNGPractice {
	
	@Test(priority=1)
	public void createUser()
	{
		System.out.println("User created");
	}
	@Test(priority=2, dependsOnMethods= "deleteUser")
	public void modifyUser()
	{
		System.out.println("User modified");
	}
	@Test(priority=3)
	public void deleteUser()
	{
		System.out.println("User deleted");
	}
}