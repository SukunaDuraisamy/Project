package Package;

import java.util.ArrayList;
import java.util.List;

public class Generics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> mylist = new ArrayList<String>();
		mylist.add("Sukuna");
		mylist.add("Sukuna");
		mylist.add("Sukuna");
		mylist.add("123");
		//mylist.add(123);
		
		for(Object obj: mylist)
		{
			//String str = (String) obj;
			System.out.println(obj);
		}
	}

}
