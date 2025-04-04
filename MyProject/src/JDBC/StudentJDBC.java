package JDBC;

public class StudentJDBC {

		public int sid;
		public String sname;
		public int phy;
		public int chem;
		public StudentJDBC(int sid, String sname, int phy, int chem) {
			
			this.sid = sid;
			this.sname = sname;
			this.phy = phy;
			this.chem = chem;
		}
		public int average(int phy,int chem)
		{
			int avg = (phy+chem)/2;
			return avg;
		}
}
