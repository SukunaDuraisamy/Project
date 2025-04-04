package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

public class StudentJDBC1 {
	static int sid;
	static int phy;
	static int chem;
	static String sname;
	static HashMap<Integer,StudentJDBC> stud;
	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		
			String jdbcurl = "jdbc:mysql://localhost:3306/mydb1";
			String uname = "root";
			String password  = "Password@12";
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(jdbcurl,uname,password);
			
			String str = "select * from stud";
			Statement stmt = con.createStatement();
			ResultSet re = stmt.executeQuery(str);
			if(re.next())
			{
				System.out.println("Executed Successfully...");
			}
			
			
			String str2 = "Insert into stud(sid,sname,phy,chem) values(?,?,?,?)";
			PreparedStatement pstmt = con.prepareStatement(str2);
			
			pstmt.setInt(1, 201);
			pstmt.setString(2, "Kowsi");
			pstmt.setInt(3, 90);
			pstmt.setInt(4, 80);
			
			int row = pstmt.executeUpdate();
			if(row > 0)
			{
				System.out.println("Executed Successfully...");
			}
		//	StudentJDBC1 std = new StudentJDBC1();
		
		//	StudentJDBC2.display();

	}

}
