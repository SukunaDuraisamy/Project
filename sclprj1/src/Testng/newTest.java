package Testng;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
public class newTest 
{
	
	@AfterClass
	public static void AfterClass()
	{
		System.out.println("In After class");
	}
	
	@BeforeClass
	public static void BeforeClass()
	{
		System.out.println("In Before Class");
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("In After Method");
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("In Before Method");
	}
	
	@Test
	public void Test1()
	{
		System.out.println("In test1");
	}
	
	@Test
	public void Test2()
	{
		System.out.println("In test2");
	}
	
	@Test
	public void Test3()
	{
		System.out.println("In test3");
	}
	
}