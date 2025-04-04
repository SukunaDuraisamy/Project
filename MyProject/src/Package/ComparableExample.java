package Package;
import java.util.*;
public class ComparableExample {

	public static void main(String[] args) {
	List<Studentcomp> student = new ArrayList<Studentcomp>();
	student.add(new Studentcomp(101,"Sukuna",20));
	student.add(new Studentcomp(152,"Srini",21));
	student.add(new Studentcomp(183,"Midhun",22));
	student.add(new Studentcomp(154,"Nandhiha",25));
	

	for(Studentcomp s: student)
	{
		System.out.println("ID: "+s.id+" Name: "+s.name+" Age: "+s.age);	
	}
	
	System.out.println();
	Collections.sort(student);
	
	for(Studentcomp s: student)
	{
		System.out.println("ID: "+s.id+" Name: "+s.name+" Age: "+s.age);
	}
}
}