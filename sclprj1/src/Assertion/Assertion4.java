package Assertion;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class Assertion4 {


	SoftAssert sa;

	@Test
	public void test1()
	{
		sa = new SoftAssert();
		sa.assertEquals(true, true);
		System.out.println("In test1");
	}

	@Test
	public void test2()
	{
		sa.assertEquals(true, true);
		System.out.println("In test2");
		sa.assertAll();
	}

	@Test
	public void test3()
	{
		sa.assertEquals(false, false);
		System.out.println("In test3");
		sa.assertAll();
	}
	}
