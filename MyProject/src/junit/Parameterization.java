package junit;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith (Parameterized.class)
public class Parameterization {

	private int num1,num2,expop;

	public Parameterization(int num1, int num2, int expop) {
		super();
		this.num1 = num1;
		this.num2 = num2;
		this.expop = expop;
		System.out.println("In constructor...");
	}
	
	@Parameterized.Parameters
	//Parameters
	public static List<Object[]> data(){
		Object b[][] = new Object[][] {
			{1,2,3},{4,5,9},{-7,-8,-15}};
			List<Object[]> c = Arrays.asList(b);
			return c;
		}
		
	public int add(int num1,int num2)
	{
		int add = num1+num2;
		System.out.println("In add method...");
		return add;
	}
	
	@Test
	public void Test()
	{
		System.out.println("In Test Method...");
		System.out.println("Num1: "+num1+" Num2: "+num2+" Expop: "+expop);
		assertEquals(expop,add(num1, num2));
		System.out.println("\n-----------------------------------------------");
	}
}
