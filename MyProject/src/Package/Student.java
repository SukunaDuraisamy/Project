package Package;

public class Student {
public int student_id;
public String name;
public int marks_cc;
public int marks_ml;

public Student(int student_id,String name,int marks_cc,int marks_ml)
{
	this.student_id = student_id;
	this.name = name;
	this.marks_cc = marks_cc;
	this.marks_ml = marks_ml;
}
public int Avg()
{
	int avg = ((marks_cc+marks_ml)/2);
	return avg;
}
public void Average()
{
	int avg = ((marks_cc+marks_ml)/2);
	System.out.println("The average marks scored by "+name+" is "+avg);
}
}