package junit;


public class junitbasic{
	int sum = 0;
	public int sum(int[] a)
	{
		for(int n : a)
		{
			sum = sum+n;
		}
		return sum;
	}
	
	
}