package Parameter;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter {
	
@Test
@Parameters({"OS"})
public void teStParameter(String OS)
{
	System.out.println("Running on OS:"+OS);
}
}
