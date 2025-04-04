package junit;

import static org.junit.Assert.assertEquals;

import java.util.Scanner;

import org.junit.Test;

public class TestSub {
	Scanner sc = new Scanner(System.in);
	@Test
	public void testSub()
	{
		Subtract ad = new Subtract();
		int m = 10;
		int n = 5;
		System.out.println("Subtract of Two numbers");
		assertEquals(m-n,ad.sub(m, n));
	}
	
	@Test
	public void testSub2()
	{
		Subtract ad = new Subtract();
		int m = 10;
		int n = 5;
		System.out.println("Subtract of Two numbers");
		assertEquals(m-n,ad.sub(m, n));
	}
}
