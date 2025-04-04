package Package;
public class Demo26 {

	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			//int c = a/b;
		//	System.out.println(c);
			int arr[] = {1,2,3,4,5};
			System.out.println(arr[10]);
		}
		catch(ArithmeticException e)
		{
			System.out.println("In catch block");
		}
		catch(ArrayIndexOutOfBoundsException ae)
		{
			System.out.println("ArrayIndexOutOfBounds Exception");
		}
		finally
		{
			System.out.println("In finally block");
		}

	}

}
