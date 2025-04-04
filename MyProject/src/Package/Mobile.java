package Package;
import java.util.*;
public class Mobile {
 int model;
public int price;
public String brand;
public int ram;


public Mobile(int model,int price,int ram,String brand)
{
	this.model = model;
	this.brand = brand;
	this.price = price;
	this.ram = ram;
}


public void Find_Mobile_By_Brand(String brnd,ArrayList<Mobile> mobile) {

	if(brand == brnd)//samsung
	{
	System.out.println("Brand name: "+brand);
	System.out.println("The model of the mobile is "+model+"\nthe price is "+price+"\nthe ram will be "+ram+"GB");
	System.out.println();
}
}


public void Display_Mobile_Price(int min,int max,ArrayList<Mobile> mobile)
{
	if((price > min) && (price < max))
	{
		System.out.println("Price: "+price);
		System.out.println("The model of the mobile is "+model+"\nthe brand is "+brand+"\nthe ram will be "+ram+"GB");
		System.out.println();
	}
}


public void Mobile_Details(int rm,int prce,ArrayList<Mobile> mobile) {
	if((ram > rm) && (price < prce))
	{
		System.out.println("Price: "+price);
		System.out.println("Ram: "+ram);
		System.out.println("The model of the mobile is "+model+"\nthe brand is "+brand);
		System.out.println();
	}
}
}