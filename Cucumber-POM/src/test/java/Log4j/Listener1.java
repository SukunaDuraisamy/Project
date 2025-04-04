package Log4j;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listener1 implements ITestListener{
	Logger log = LogManager.getLogger(Listener1.class);
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		String p = "path", fn = "filename";
		
		System.out.println(" :Test Failed: "+result.getName());
		Reporter.log(" : Screenshot Filename: "+p+" "+fn);
	}
	
	@Override
	public void onTestStart(ITestResult result)
	{
		BasicConfigurator.configure();
		log.info("Test Name : "+result.getName()+" : Started");
		Reporter.log(" : Test Started: "+result.getName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		Reporter.log(" : Test Success: "+result.getName());
	}
}