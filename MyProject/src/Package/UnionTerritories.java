package Package;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UnionTerritories {
	public static void main(String[] args)
	{
		List<String> ut = new ArrayList<String>();
		
		ut.add("andaman_and_nicobar");
		ut.add("mumbai");
		ut.add("daman_and_diu");
		ut.add("goa");
		ut.add("jammu_and_kashmir");
		ut.add("pune");
		ut.add("ladakh");
		ut.add("puducherry");
		
	
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Age: ");
		int age = sc.nextInt();
		System.out.println("Enter the Location: ");
		String Location = sc.next();
		System.out.println("Are you specially abled person(true/false)");
		boolean b = sc.nextBoolean();

		System.out.println("Enter your name: ");
		String name = sc.next();
		
		if((age >= 18) && (age <= 37))
		{
			System.out.println("You are eligible because your age is: "+age);
			
			
			
			if(b == true)
			{
				System.out.println("You are not eligible because you are specially abled person");
			}
			else
			{
//				System.out.println("You are eligible because you are not specially abled person");
				
				
				if(ut.contains(Location))
					{
						System.out.println("You're location is not eligible to apply because you're from one of the union territory");
					}
					else
					{
						System.out.println("You're Location is eligible to apply because you're not from one of the union territory");
					}	 
				}
		}
		else
		{
			System.out.println("You are not eligible to apply because your age: "+age);
		}
		
	}

}
