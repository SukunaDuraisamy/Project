package project;

import org.testng.Assert;
import org.testng.annotations.Test;

public class dependency2
{
	@Test
	public void login()
	{
		System.out.println("In login method");
		Assert.assertEquals(true, false);
	}
	
	@Test(dependsOnMethods = "login")
	public void verifyDashboard()
	{
		System.out.println("Dashboard verification Passed");
	}
}

