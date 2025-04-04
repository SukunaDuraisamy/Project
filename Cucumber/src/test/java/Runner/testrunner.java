package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src//test//resource//Features2"}, //location
					glue = {"stepdef"}, //step definition
					plugin = {"pretty","html:target/htmlreports/report.html"}, //report 
					tags = "@set1"
					)

public class testrunner extends AbstractTestNGCucumberTests{

}
