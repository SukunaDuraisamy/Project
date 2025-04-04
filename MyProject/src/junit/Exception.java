package junit;

import org.junit.Test;

public class Exception {

	@Test(expected = ArithmeticException.class)
	public void Test1()
	{
		int a = 1/0;
	}
	
	@Test(expected = ArrayIndexOutOfBoundsException.class)
	public void Test2()
	{
		int ar[] = new int[4];
		ar[10] = 10;
	}
}
