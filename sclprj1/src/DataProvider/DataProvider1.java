package DataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {

	@DataProvider(name="testdata")
	public Object[] getData()
	{
		Object[] testdata = new Object[] {"user1","user2","user3","user4"};
		return testdata;
	}
	
	@Test(dataProvider = "testdata")
		public static void test(String uid)
		{
			System.out.println("User: "+uid);
		}
	}