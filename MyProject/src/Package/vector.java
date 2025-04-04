package Package;
import java.util.*;
public class vector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> vec = new Vector<String>();
		vec.add("Sukuna");
		vec.add("Srinivas");
		vec.add("Midhun");
		System.out.println(vec);
		
		vec.add("Vignesh");
		vec.add("Nandhitha Gokul");
		System.out.println(vec);
		System.out.println("Remove: "+vec.remove(3));
		System.out.println(vec);

for(String name: vec)
{
	System.out.println(name);
}
}

}
