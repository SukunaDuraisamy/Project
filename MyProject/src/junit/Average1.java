package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import org.junit.BeforeClass;
import org.junit.AfterClass;
public class Average1 {
	private int[][] a;
	Average av = new Average();
	@Before
	public void Before()
	{
	 a = new int[][] {
			{80,70,95,81},
			{52,45,86,61},
			{65,48,79,64}
			
		};
	}
	
	@BeforeClass
	public static void BeforeClass()
	{
		System.out.println("Before Class...");
	}
	
	
	@AfterClass
	public static void AfterClass()
	{
		System.out.println("After Class...");
	}
	@After
	public void After()
	{
		System.out.println();
	}
	
	@Test
	public void test1()
	{
		int d[] = a[0];
		System.out.println("AI: "+d[0]+" DS: "+d[1]+" ML: "+d[2]+" Average:  "+d[3]);
		assertEquals(d[3],av.average(d[0],d[1],d[2]));
	}
	
	@Test
	public void test2()
	{
		int d[] = a[1];
		System.out.println("AI: "+d[0]+" DS: "+d[1]+" ML: "+d[2]+" Average:  "+d[3]);
		assertEquals(d[3],av.average(d[0],d[1],d[2]));
	}
	@Test
	public void test3()
	{
		int d[] = a[2];
		System.out.println("AI: "+d[0]+" DS: "+d[1]+" ML: "+d[2]+" Average:  "+d[3]);
		assertEquals(d[3],av.average(d[0],d[1],d[2]));
	}
	
	
}