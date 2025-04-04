package Package;
import java.util.*;
public class Nongenerics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List mylist = new ArrayList();
		mylist.add("Sukuna");
		mylist.add("Sukuna");
		mylist.add("Sukuna");
		mylist.add("123");
		mylist.add(123);
		
		for(Object obj: mylist)
		{
			String str = (String) obj;
			System.out.println(str);
		}
	}

}
