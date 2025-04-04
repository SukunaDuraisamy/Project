package Package;
import java.util.*;
//import java.util.Arrays;
//import java.util.List;

public class Arraycollection {

	public static void main(String[] args) {

		int num[] = {5,78,63,44,3,101,156,152};
		List<Integer> nlist = Arrays.asList(5,78,63,44,3,101,156,152);
		
		//without sorting
		System.out.println(nlist);
		
		
		//After sorting
		System.out.println();
		Collections.sort(nlist);
		System.out.println(nlist);
		
		
		//After reversing
		System.out.println();
		Collections.reverse(nlist);
		System.out.println(nlist);
		
	}

}
