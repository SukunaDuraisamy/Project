package Package;

import java.util.HashMap;
import java.util.Map.Entry;

public class OnlinePurchase {

	public static void main(String[] args) {
HashMap<Integer,Flipkart> ekart = new HashMap<Integer,Flipkart>();
		
		Flipkart f1 = new Flipkart(101,"Toner",399,"Dot & key",8);
		Flipkart f2 = new Flipkart(102,"Serum",699,"Minimalist",10);
		Flipkart f3 = new Flipkart(103,"Moistorizer",499,"Aqualogica",2);
		Flipkart f4 = new Flipkart(104,"Sunscreen",429,"Acne UV",15);
		Flipkart f5 = new Flipkart(105,"Concealer",389,"INSIGHT",6);
		Flipkart f6 = new Flipkart(106,"Primer",155,"Fitme",4);
		Flipkart f7 = new Flipkart(107,"Foundation",650,"Lakme",20);
		Flipkart f8 = new Flipkart(108,"Compact Powder",239,"Matte",7);
		Flipkart f9 = new Flipkart(109,"Blush",120,"Sugar",25);
		Flipkart f10 = new Flipkart(110,"Highlighter",215,"INSIGHT",15);
		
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
		
		for(Entry<Integer, Flipkart> e_kart: ekart.entrySet())
		{
			Flipkart flipkart = e_kart.getValue();
			System.out.println("Product ID: "+e_kart.getKey()+"\nProduct Name: "+flipkart.product_name+"\nPrice: "+flipkart.price+"\nBrand: "+flipkart.brand+"\nQuanity: "+flipkart.quantity);
			System.out.println();
			
		//	if()
		}
		
//		public int display(int product_id,int units)
//		{
//			System.out.println();
//		}
//
//	}

	}
}
