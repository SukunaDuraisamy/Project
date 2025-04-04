package stepdef;

import org.openqa.selenium.By;
import org.testng.Assert;

import Utilities.Baseclass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.login_page;
import pom.product_page;

public class Login_1 extends Baseclass
{
	login_page lp;
	product_page pp;
	
	@Given("Login page is displayed")
	public void login_page_is_displayed() {
	   launch_chrome("https://www.saucedemo.com/");
	   lp = new login_page(dr);
	   pp = new product_page(dr);
	   System.out.println("Login page");
	   
	}
	
	@When("^User enters valid \"(.*)\" and \"(.*)\"$")
	public void user_enters_valid_username_and_password(String uname,String pswd) {
	   lp.name(uname);
	   lp.pswd(pswd);
	}
	
	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
	    lp.login();
	}
	
	@Then("Product page is displayed")
	public void product_page_is_displayed() {
		String atitle = pp.get_title();
		Assert.assertEquals("Products", atitle);
		System.out.println("Product page is displayed");
	    
	}
}