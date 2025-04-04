package Package;
import java.util.*;
public class Linkedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> ll = new LinkedList<>();
		ll.add("Sukuna");
		ll.add("Srini");
		ll.add("Midhun");
		ll.add("Nandhithasri");
		
		System.out.println(ll);
		ll.add("Vignesh");
		
		System.out.println(ll);
		
		System.out.println("First: "+ll.getFirst());
		System.out.println("First: "+ll.getLast());
		
		System.out.println("Remove: "+ll.remove(3));
		System.out.println(ll);
		
		for(String name: ll)
		{
			System.out.println(name);
		}
	}

}
