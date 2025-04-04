package junit;

import static org.junit.Assert.*;

import java.util.HashMap;

import org.junit.Test;

public class FlipkartTest extends FlipkartMap{
	
	
	static HashMap<Integer,Flipkart> fkart = new HashMap<Integer,Flipkart>();;

	@Test
	public void test1() {
		Flipkart flp = new Flipkart(7,"Foundation",7750,"Lakme",15);
		//Flipkart flp = new Flipkart(7,"Foundation",13000,"Lakme",20);	
		fkart.put(flp.product_id, flp);
	//	equals(fkart.equals(ekart1));
		assertTrue(fkart.equals(ekart1));
		assertTrue(true);
		
	}
	
}
