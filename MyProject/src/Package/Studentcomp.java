package Package;

public class Studentcomp implements Comparable<Studentcomp>{
	public int id;
	public String name;
	public int age;
	
	public Studentcomp(int id,String name, int age)
	{
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
/*	public void display()
	{
		System.out.println("ID: "+id+" Name: "+name+" Age: "+age);
	}*/
	public int compareTo(Studentcomp s)
	{
		return s.id - this.id;
	}
}