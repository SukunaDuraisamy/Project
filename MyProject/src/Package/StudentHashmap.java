package Package;
import java.util.*;
import java.util.Map.Entry;
public class StudentHashmap {

	public static void main(String[] args) 
	{
		HashMap<Integer,StudentBasic> stud = new HashMap<Integer,StudentBasic>();
		
		StudentBasic s1 = new StudentBasic(101,"Sukuna",85);
		StudentBasic s2 = new StudentBasic(102,"Srini",90);
		StudentBasic s3 = new StudentBasic(103,"Midhun",92);
		StudentBasic s4 = new StudentBasic(104,"Nandhithasri",94);
		StudentBasic s5 = new StudentBasic(105,"Gokul",86);
		
		stud.put(s1.id, s1);
		stud.put(s2.id, s2);
		stud.put(s3.id, s3);
		stud.put(s4.id, s4);
		stud.put(s5.id, s5);
		
	//	System.out.println(stud.remove(105));
		
		for(Entry<Integer, StudentBasic> student : stud.entrySet())
		{
			StudentBasic s6 = student.getValue();
			System.out.println("ID: "+student.getKey()+"\nName: "+s6.name+"\nMark: "+s6.mark);
			System.out.println();
		}	
	}
}