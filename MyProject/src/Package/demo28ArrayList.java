package Package;
import java.util.*;
public class demo28ArrayList{
public static void main(String[]args)
	{
		ArrayList<Demo27Student> student = new ArrayList<Demo27Student>();
		Demo27Student s1 = new Demo27Student(156,"Sukuna");
		Demo27Student s2 = new Demo27Student(132,"Nandhithasri");
		Demo27Student s3 = new Demo27Student(152,"Srinivas");
		Demo27Student s4 = new Demo27Student(123,"Midhun");
		
		student.add(s1);
		student.add(s2);
		student.add(s3);
		student.add(s4);
		
		//Demo27Student s5 = student.get(0);
		for(Demo27Student s5 : student)
		{
		//if(s5.id == 156)
		{
			System.out.println("Student name is: "+s5.name+" and their id is: "+s5.id);
		}
		}
	}
}