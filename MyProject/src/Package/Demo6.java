package Package;
import java.util.*;
public class Demo6 {

	public static void main(String[] args) {
		int a= 50;
		int b = 5;
		Scanner sc = new Scanner(System.in);
		char c = sc.next().charAt(0);
		switch(c)
		{
		
		case '+':
		{
				System.out.println("Add: "+(a+b));
				break;
		}
		
		case '-':
		{
				System.out.println("Sub: "+(a-b));
				break;
		}
		
		case '*':
		{
				System.out.println("Multiple: "+(a*b));
				break;
		}
		
		case '/':
		{
				System.out.println("Divide: "+(a/b));
				break;
		}
		
		default:
			System.out.println("Default is executing....");
		}
	}

}
