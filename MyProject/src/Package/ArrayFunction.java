package Package;

import java.util.Arrays;

public class ArrayFunction {
	
	public static void display(int[] a)
	{
		for(int n : a)
		{
			System.out.print(n+" ");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,85,96,14,35,52,56};
		
		for(int i = 0; i<arr.length;i++)
				{
			System.out.print(arr[i]+" ");
				}
		System.out.println();
		display(arr);
		
		System.out.println();
		Arrays.sort(arr);
		display(arr);
		
		int position = Arrays.binarySearch(arr, 52);
		System.out.println("\nPosition: "+position);
		
		int[] arr1 = new int[5];
		int[] arr2 = new int[5];
		
		Arrays.fill(arr1, 5);
		Arrays.fill(arr2, 5);
		
		display(arr1);
		System.out.println();

		boolean b = Arrays.equals(arr1, arr2);
		System.out.println(b);
	}

}
