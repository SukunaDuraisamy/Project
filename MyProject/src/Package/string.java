package Package;

import java.util.Scanner;

public class string {

	public static void main(String[] args) 
	{
		
		String str ="Name : Surya";
		Scanner sc = new Scanner(System.in);
		System.out.println(str.substring(7,12));
		//System.out.println(str.substring(7));
		String str1 = sc.nextLine();
		System.out.println(str1.substring(7));
	}
}
