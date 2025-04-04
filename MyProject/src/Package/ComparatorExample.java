package Package;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorExample {

	public static void main(String[] args) {
		List<Studentcomp> student = new ArrayList<Studentcomp>();
		student.add(new Studentcomp(101,"Sukuna",29));
		student.add(new Studentcomp(152,"Srini",21));
		student.add(new Studentcomp(183,"Midhun",32));
		student.add(new Studentcomp(154,"Nandhiha",25));
		

		for(Studentcomp s: student)
		{
			System.out.println("ID: "+s.id+" Name: "+s.name+" Age: "+s.age);	
		}
		
		System.out.println();
		
		
		Collections.sort(student, new NameComparator());
		
		for(Studentcomp s: student)
		{
			System.out.println("ID: "+s.id+" Name: "+s.name+" Age: "+s.age);
		}
		
		System.out.println();
		Collections.sort(student, new RollnoComparator());
		
		for(Studentcomp s: student)
		{
			System.out.println("ID: "+s.id+" Name: "+s.name+" Age: "+s.age);
		}
	}

}