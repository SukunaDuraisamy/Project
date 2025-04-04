package junit;

import static org.junit.Assert.*;

import org.junit.Test;

import Package.AddEven;

public class AddEvenTest {
	
	AddEven e =new AddEven();

	int num = 123456;
	int num1 = 78912;

	@Test
	public void test() {
		int number = e.sumOfDigits(num);
		assertEquals(number,12);
		
	}
	
	@Test
	public void test1() {
		int number = e.sumOfDigits(num);
		assertEquals(number,12);
		
	}
	
	@Test
	public void test2()
	{
		int number = e.sumOfDigits(num1);
		assertEquals(number,10);
		System.out.println("In test 2");
	}

}