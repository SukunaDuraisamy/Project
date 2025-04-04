package junit;

public class BusBooking {
	public int routeid;
	public String Bfrom; 
	public String Bto;
	public int Tseats;
	public int Rseats;
	public int cost;
	public BusBooking(int routeid, String bfrom, String bto, int tseats, int rseats, int cost) {
		
		this.routeid = routeid;
		this.Bfrom = bfrom;
		this.Bto = bto;
		this.Tseats = tseats;
		this.Rseats = rseats;
		this.cost = cost;
	}
	
	
}
