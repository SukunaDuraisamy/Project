package JDBC;

public class Student {
	public int sid;
	public String sname;
	public int phy;
	public int chem;
	
	public Student(int sid, String sname, int phy, int chem) {
		this.sid = sid;
		this.sname = sname;
		this.phy = phy;
		this.chem = chem;
	
	}
	public Student()
	{
		
	}
	public int average(int phy,int chem) {
		int average = (phy+chem)/2;
		return average;
	}
	
	
	
}
