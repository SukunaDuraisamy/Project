package stepdef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Utilities.ScenarioContext;
import Utilities.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	
	static TestContext test;
@Given("The Login is displayed")
public void loginpage()
{
	WebDriver dr = new EdgeDriver();
	dr.get("https://www.saucedemo.com/");
	System.out.println("Login is successfull");
	test = new TestContext();
}

@When("^User enters valid \"(.*)\" and \"(.*)\"$")
public void userdetails(String uid,String pswd)
{
	System.out.println("Username and password");
	test.set(ScenarioContext.USERNAME.toString(), uid);
	test.set(ScenarioContext.SESSION_TOKEN.toString(),"asd123");
}

@Then("User session should be available")
public void usersession()
{
	String uid = (String) test.get(ScenarioContext.USERNAME.toString());
	String a = (String) test.get(ScenarioContext.SESSION_TOKEN.toString());
	System.out.println("username: "+uid+" Password: "+a);
}
}
