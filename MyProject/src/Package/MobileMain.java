package Package;
import java.util.*;
public class MobileMain {

	public static void main(String[] args) {
		ArrayList<Mobile> mobile = new ArrayList<Mobile>();
		
		Mobile person1 = new Mobile(123,25000,256,"Vivo");
		Mobile person2 = new Mobile(456,40000,128,"Samsung");
		Mobile person3 = new Mobile(789,22000,512,"Redme");
		Mobile person4 = new Mobile(147,9000,256,"Vivo");
		Mobile person5 = new Mobile(258,37000,128,"Realme");
		Mobile person6 = new Mobile(369,73500,256,"Samsung");
		Mobile person7 = new Mobile(158,8000,256,"Oppo");
		Mobile person8 = new Mobile(357,58499,256,"Samsung");
		Mobile person9 = new Mobile(842,150000,256,"Iphone");
		Mobile person10 = new Mobile(986,16000,256,"Vivo");
		
		
		mobile.add(person1);
		mobile.add(person2);
		mobile.add(person3);
		mobile.add(person4);
		mobile.add(person5);
		mobile.add(person6);
		mobile.add(person7);
		mobile.add(person8);
		mobile.add(person9);
		mobile.add(person10);
		

		for(Mobile mobiles: mobile)
		{
		mobiles.Find_Mobile_By_Brand("Samsung",mobile);
		}
		
		System.out.println();
		System.out.println("----------------------------------------------");
		
		for(Mobile mobiles: mobile)
		{
		mobiles.Display_Mobile_Price(15000,20000,mobile);
		}
		
		System.out.println();
		System.out.println("----------------------------------------------");
		
		for(Mobile mobiles: mobile)
		{
		mobiles.Mobile_Details(6, 10000,mobile);
		}
		
		System.out.println();
		System.out.println("----------------------------------------------");
		
		}

	}