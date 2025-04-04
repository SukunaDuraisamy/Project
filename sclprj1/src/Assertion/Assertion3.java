package Assertion;


	import org.testng.Assert;
	import org.testng.Reporter;
	import org.testng.annotations.Test;

	public class Assertion3 {

		@Test
		public void test1()
		{
			String s = "hello";
			Reporter.log("Expected: "+s);
			
			Assert.assertEquals(true, true);
			System.out.println("In test1");
		}
		
		@Test
		public void test2()
		{
			Assert.assertEquals(true, true);
			System.out.println("In test2");
		}
		
		@Test
		public void test3()
		{
			Assert.assertEquals(false, false);
			System.out.println("In test3");
		}
	}


