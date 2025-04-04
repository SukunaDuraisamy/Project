package DataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider2 {

	@DataProvider(name="testdata")
	public Object[][] getData()
	{
		Object[][] testdata = new Object[][] {{"user1","pswd"},{"user2","pswd"},{"user3","pswd"},{"user4","pswd"}};
		return testdata;
	}
	
	@Test(dataProvider = "testdata")
		public static void test(String uid,String pswd)
		{
			System.out.println("User: "+uid+" Password: "+pswd);
		}
}
