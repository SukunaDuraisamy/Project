package JDBC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class JDBCProgram
{
	public static void main(String[]args) throws SQLException, ClassNotFoundException
	{
		
		//Database Credentials
		String jdbcurl = "jdbc:mysql://localhost:3306/mydb1";
		String uname = "root";
		String password = "Password@12";
		
		//Load the JDBC Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Establish connection
		Connection con = DriverManager.getConnection(jdbcurl,uname,password);
		
		//Create a statement
		Statement stmt = con.createStatement();
		
		//Execute a query
		String q = "Select deptid,ename,sid from Student";
		
		//store the result
		ResultSet rs = stmt.executeQuery(q);
		
		//To execute the result
		while(rs.next())
		{
			int id = rs.getInt("deptid");
			String n = rs.getString("ename");
			int sid = rs.getInt("sid");
			System.out.println(id+" "+n+" "+sid);
		}
		
		//close the connection
		con.close();
	}
}