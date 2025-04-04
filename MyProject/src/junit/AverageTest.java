package junit;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith (Parameterized.class)
public class AverageTest {

	private int AI,DS,ML;

	public AverageTest(int AI, int DS, int ML) {
		
		this.AI = AI;
		this.DS = DS;
		this.ML = ML;
	}
	
	
	@Parameterized.Parameters
	
	public static List<Object[]> data(){
		Object b[][] = new Object[][] {
			{90,80,77},{85,74,53},{95,86,54},{65,75,59},{68,69,75}
		};
		
		List<Object[]> c = Arrays.asList(b);
		return c;
	}
	
	@Test
	public void Test()
	{
		System.out.println("Test result values...");
		Average ad = new Average();
		int aver = (AI+DS+ML)/3;
		System.out.println("AI: "+AI+" DS: "+DS+" ML: "+ML+" Average: "+aver);
		assertEquals(aver,ad.average(AI,DS,ML));
		System.out.println("\n-----------------------------------------------");
	}
}
