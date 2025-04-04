package junit;

import java.util.Map.Entry;
import java.sql.SQLException;
import java.util.HashMap;


public class dataFunction extends dataFunction1{



public dataFunction() {
		super();
		// TODO Auto-generated constructor stub
	}

static HashMap<Integer,BusBooking> hmt2;
//static int Routeid;

public static void getData()
{
	for(Entry<Integer, BusBooking> bus : hmt1.entrySet())
	{
		BusBooking bbook = bus.getValue();
		System.out.println("RouteID: "+bbook.routeid+" From: "+bbook.Bfrom+" To: "+bbook.Bto+" Remaining Seats: "+bbook.Rseats+" Cost: "+bbook.cost);
	}
	System.out.println("----------------------------------------------------------------------------------------");
	
}

public static void putData() throws ClassNotFoundException, SQLException
{
	System.out.println("At put data");
	
}
}