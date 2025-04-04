package junit;

import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.AfterClass;
import org.junit.Before;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.After;


public class Assert {
	static int a = 5;
	static int b = 15;
	@BeforeClass
	public static void beforeclass()
	{
		System.out.println("Before class");
	}
	
	@Before
	public void Before() {
		System.out.println("Before");
	}
	
	@Test
	public void Test()
	{
	
		assertTrue(a < b);
	}
	
	@Test
	public void Test1()
	{
	
		assertFalse(a > b);
	}

	
	@Test
	public void Test2()
	{
	
		assertEquals(5,a);
	}
	
	@After
	public void After()
	{
		System.out.println("After");
	}
	
	@AfterClass
	public static void AfterClass() {
		System.out.println("After Class");
	}
}
