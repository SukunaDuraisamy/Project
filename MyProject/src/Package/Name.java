package Package;

import java.util.Scanner;

public class Name {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		int in1 = str.indexOf(' ')+1;
		int in2 = str.indexOf(',');
		System.out.println("Substring: "+str.substring(in1, in2));
	}

}
