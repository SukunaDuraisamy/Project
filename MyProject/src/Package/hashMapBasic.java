package Package;
import java.util.*;
public class hashMapBasic {

	public static void main(String[] args) {
		HashMap<Integer,String> map = new HashMap<Integer,String>();
		
		map.put(1,"Sukuna");
		map.put(2, "Srinivas");
		map.put(3, "Nandhitha");
		map.put(4, "Midhun");
		
		System.out.println(map);
		System.out.println(map.remove(3));
		System.out.println(map);

	}

}
