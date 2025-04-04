package junit;

import static org.junit.Assert.*;

import org.junit.Test;

public class junitbasicTest {
	
	junitbasic s;
	int[] arr = {12,58,78,2};
	
	@Test
	public void test() {
		s = new junitbasic();
		System.out.println("in test1");
		int m = s.sum(arr);
		assertEquals(m,150);
	}
	
	@Test
	public void test1() {
		System.out.println("in test2");
	}
	
	@Test
	public void test2() {
		System.out.println("in test3");
	}


}
