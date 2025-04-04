package NewPackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Package.UnionTerritories;

public class ArmedForce
{
	public static void main(String[] args)
	{
		List<String> ut = new ArrayList<String>();
		
		ut.add("Andaman and Nicobar Islands");
		ut.add("Chandigarh");
		ut.add("Dadra and Nagar Haveli and Daman and Diu");
		ut.add("Delhi");
		ut.add("Jammu and Kashmir");
		ut.add("Lakshadweep");
		ut.add("Ladakh");
		ut.add("Puducherry");
		
	
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Age: ");
		int age = sc.nextInt();
		System.out.println("Enter your name: ");
		String name = sc.next();
		
		
		if((age >= 18) && (age <= 35))
		{
			System.out.println("You are eligible to apply...");
			
			
			System.out.println("Are you specially abled person");
			boolean b = sc.nextBoolean();
			if(b == true)
			{
				System.out.println("You are not eligible because you are specially abled person");
			}
			else
			{
				System.out.println("You are eligible");
				System.out.println("Enter the Location: ");
				
				String Location = sc.next();
				
				if(ut.contains(Location))
					{
						System.out.println("You're location is not eligible to apply");
					}
					else
					{
						System.out.println("You're Location is eligible to apply");
					}	
				}
		}
		else
		{
			System.out.println("You are not eligible to apply");
		}
		
	}
}