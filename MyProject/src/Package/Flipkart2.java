package Package;
import java.util.*;
public class Flipkart2 {
	
	static HashMap<Integer,Flipkart> ekart;
	static HashMap<Integer,Flipkart> ekart1 = new HashMap<Integer,Flipkart>();

	public static void main(String[] args) {
		
		ekart = new HashMap<Integer,Flipkart>();
		
		Flipkart f1 = new Flipkart(1,"Toner",399,"Dot & key",8);
		Flipkart f2 = new Flipkart(2,"Serum",699,"Minimalist",10);
		Flipkart f3 = new Flipkart(3,"Moistorizer",499,"Aqualogica",2);
		Flipkart f4 = new Flipkart(4,"Sunscreen",429,"Acne UV",15);
		Flipkart f5 = new Flipkart(5,"Concealer",389,"INSIGHT",6);
		Flipkart f6 = new Flipkart(6,"Primer",155,"Fitme",4);
		Flipkart f7 = new Flipkart(7,"Foundation",650,"Lakme",20);
		Flipkart f8 = new Flipkart(8,"Compact Powder",239,"Matte",7);
		Flipkart f9 = new Flipkart(9,"Blush",120,"Sugar",25);
		Flipkart f10 = new Flipkart(10,"Highlighter",215,"INSIGHT",15);
		Flipkart f11 = new Flipkart(11,"Exit",0,null,0);
		
		ekart.put(f1.product_id, f1);
		ekart.put(f2.product_id, f2);
		ekart.put(f3.product_id, f3);
		ekart.put(f4.product_id, f4);
		ekart.put(f5.product_id, f5);
		ekart.put(f6.product_id, f6);
		ekart.put(f7.product_id, f7);
		ekart.put(f8.product_id, f8);
		ekart.put(f9.product_id, f9);
		ekart.put(f10.product_id, f10);
		ekart.put(f11.product_id, f11);
		
		FlipkartMap.display();
		FlipkartMap.buyItem();
	}
}