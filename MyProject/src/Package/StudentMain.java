package Package;

public class StudentMain {

	public static void main(String[] args) {
		
		Student student = new Student(101,"Sukuna",45,55);
		student.Average();
		
		Student student2 = new Student(102,"Nandhitha",68,95);
		student2.Average();
		
		Student student3 = new Student(103,"Archana",86,71);
		student3.Average();
		
		if((student.Avg() > student2.Avg()) || student.Avg() > student3.Avg())
		{
			System.out.println("With marks "+student.Avg()+","+student.name+" is the highest scorer");
		}
		
		else if(student2.Avg() > student3.Avg()){
			System.out.println("With marks "+student2.Avg()+","+student2.name+" is the highest scorer");
		}
		
		else
		{
			System.out.println("With marks "+student3.Avg()+","+student3.name+" is the highest scorer");
		}
	}

}
