package junit;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map.Entry;

public class dataFunction2 extends dataFunction{

static HashMap<Integer,BusBooking> hmt2 = new HashMap<Integer,BusBooking>();

	public static void Bookseats() throws ClassNotFoundException, SQLException
	{
		Scanner sc = new Scanner(System.in);
		int Routeid = sc.nextInt();
		int seats ;

		int rseats = 0;
		int total = 0;
		if(hmt1.containsKey(Routeid))
		{
		System.out.println("Bus Available at this Route...");
		System.out.println("Enter No of Seats you need to book...");
		seats = sc.nextInt();
		for(Entry<Integer, BusBooking> bus : hmt1.entrySet())
		{
			int b = bus.getKey();
			BusBooking bk = bus.getValue();
			if(bk.routeid == Routeid)
			{
				if(bk.Rseats < seats)
				{
				System.out.println("The entered amount of seats is not available, the available seat is: "+bk.Rseats);
				}
				else
				{
				total = bk.cost * seats;
				System.out.println("No of seats: "+seats+" and the total bill is: "+total);
				rseats = bk.Rseats - seats;
				System.out.println("The Available seats remaining: "+rseats);
				hmt2 = new HashMap<>();
				for(Entry<Integer, BusBooking> bus1 : hmt1.entrySet())
				{
					hmt2.put(bus1.getKey(), bus1.getValue());
					System.out.println();
			    }
				}
			}
			else
			{
				continue;
			}
			dataFunction2.Bookseats();
		}
			
		}
		else
		{
			System.out.println("No RouteID available as: "+Routeid);
		}
		
	}
	
	
}