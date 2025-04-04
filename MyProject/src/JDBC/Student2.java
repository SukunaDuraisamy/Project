package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class Student2 extends Student {
	public static void main(String[] args) throws SQLException, ClassNotFoundException{
	String jdbcurl = "jdbc:mysql://localhost:3306/mydb1";
	String uname = "root";
	String password  = "Password@12";
	
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection(jdbcurl,uname,password);
	Map<Integer, Student> hm = new HashMap<>();
/*String str = "Insert into Student(sid,sname,phy,chem) values(?,?,?,?)";
	PreparedStatement pstmt = con.prepareStatement(str);
	pstmt.setInt(1, 116);
	pstmt.setString(2, "Amir");
	pstmt.setInt(3, 56);
	pstmt.setInt(4, 63);
	int r = pstmt.executeUpdate();
	if(r > 0)
	{
		System.out.println("Value inserted Successfullyyy.....");
	}*/
	
	String str1 = "Select * from Student";
	Statement pstmt1 = con.createStatement();
	ResultSet rs1 = pstmt1.executeQuery(str1);
	while(rs1.next())
	{
		int sid = rs1.getInt("sid");
		String sname = rs1.getString("sname");
		int phy = rs1.getInt("phy");
		int chem = rs1.getInt("chem");
		Student s = new Student();
		Student student = new Student(sid,sname,phy,chem);
		hm.put(s.sid, student);
		int average = (phy+chem)/2;
		System.out.println(average);
		for(Student stud:hm.values())
		{
			System.out.println(stud.sid+" "+stud.sname+" "+stud.phy+" "+stud.chem+" "+stud.average(phy, chem));
		}
		
	}
	//String str2 = "Insert into Student(avg) values(?)";
	
	con.close();
	
	
		
	}
	
}
