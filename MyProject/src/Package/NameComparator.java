package Package;

import java.util.Comparator;

public class NameComparator implements Comparator<Studentcomp>{
	public int compare(Studentcomp s1, Studentcomp s2)
	{
		//return s1.name.compareTo(s2.name);//ascending
		return s2.name.compareTo(s1.name);//decending
	}
}
