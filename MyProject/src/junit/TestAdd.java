package junit;

import static org.junit.Assert.assertEquals;

import java.util.Scanner;

import org.junit.Test;

public class TestAdd {
	Scanner sc = new Scanner(System.in);

	@Test
	public void testAdd()
	{
		Add ad = new Add();
		int m = 10;
		int n = 5;
		System.out.println("Add of Two numbers");
		assertEquals(m+n,ad.add(m, n));
	}
	@Test
	public void testAdd2()
	{
		Add ad = new Add();
		int m = 10;
		int n = 5;
		System.out.println("Add of Two numbers");
		assertEquals(m+n,ad.add(m, n));
	}
}
