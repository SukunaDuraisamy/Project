package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteValue {

	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		String jdbcurl = "jdbc:mysql://localhost:3306/mydb1";
		String uname = "root";
		String password  = "Password@12";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(jdbcurl,uname,password);
		String stmt = "Delete from Student where sid = ?";
		PreparedStatement pstmt = con.prepareStatement(stmt);
		
		pstmt.setInt(1,156);
		
		
		int row = pstmt.executeUpdate();
		if(row > 0)
		{
			System.out.println("Row deleted Successfully....");
		}
		con.close();

	}

}
