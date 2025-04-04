package Package;

import java.util.Comparator;

public  class RollnoComparator implements Comparator<Studentcomp> {

	public int compare(Studentcomp s1,Studentcomp s2)
	{
		return s2.id - s1.id;
	}
}
