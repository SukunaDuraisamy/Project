package Package;

public class Genericdatastore {
public static void main(String[]args)
{
	DataStore<Integer> intStore = new DataStore<Integer>();
	intStore.setData(500);
	System.out.println(intStore.getData());
	
	DataStore<String> strstore = new DataStore<>();
	strstore.setData("Sukuna");
	System.out.println(strstore.getData());
	
	DataStore<Float> fltstore = new DataStore<>();
	fltstore.setData(12.05f);
	System.out.println(fltstore.getData());
}
}   