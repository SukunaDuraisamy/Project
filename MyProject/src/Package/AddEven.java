package Package;

public class AddEven {

	public static void main(String[] args) {
		
	}
	public int sumOfDigits(int num)
	{
	//	int num = 12345;
		int rem = 0;
		int sum = 0;
		while(num>0)
		{
			rem = num%10;
			if(rem%2 == 0)
			{
			sum = sum+rem;
			}
			num = num/10;
		}
		System.out.println(sum);
		return sum;
	}
}