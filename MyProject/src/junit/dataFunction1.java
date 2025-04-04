package junit;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.sql.Statement;

public class dataFunction1   {
	
	static HashMap<Integer,BusBooking> hmt1;
	
	public static void main(String[]args) throws SQLException, ClassNotFoundException
	{
		String jdbcurl = "jdbc:mysql://localhost:3306/mydb1";
		String uname = "root";
		String password  = "Password@12";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(jdbcurl,uname,password);
		String str = "Select * from busRoute";
		Statement stmt = (Statement) con.createStatement();
		hmt1 = new HashMap<Integer,BusBooking>();
		ResultSet rs = stmt.executeQuery(str);
		while(rs.next())
		{
			int id = rs.getInt("routeid");
			String from = rs.getString("Bfrom");
			String to = rs.getString("Bto");
			int tseat = rs.getInt("Tseats");
			int rseat = rs.getInt("Rseats");
			int cost = rs.getInt("cost");
			BusBooking bs = new BusBooking(id,from,to,tseat,rseat,cost);
			hmt1.put(bs.routeid, bs);
		}
	
		
		dataFunction.getData();
		dataFunction2.Bookseats();
		dataFunction.putData();
		
		con.close();
	}

}
