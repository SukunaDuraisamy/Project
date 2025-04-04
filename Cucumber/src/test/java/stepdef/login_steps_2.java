package stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_steps_2 {
	
	WebDriver dr;
//	@Given("The login page is displayed")
//	public void the_login_page_is_displayed() {
//		dr = new ChromeDriver();
//	    dr.get("https://www.saucedemo.com/");
//	    System.out.println("Login is successfull");
//	}

	@When("^User enters\"(.*)\" and \"(.*)\"$")
	public void user_enters_standard_user_and(String name,String pswd) {
	  dr.findElement(By.id("user-name")).sendKeys(name);
	  dr.findElement(By.id("password")).sendKeys(pswd);
	  System.out.println("Username and Password Entered");
	}

	@When("^User clicks on the login button$")
	public void login()
	{
		System.out.println("Login");
		dr.findElement(By.xpath("//input[@id='login-button']")).click();
	}
	
	
	@Then("The application should display the message \"(.*)\"$")
	public void the_application_should_display_the_message(String msg) {
		String s = dr.findElement(By.xpath("//span[@class='title']")).getText();
		Assert.assertEquals(msg, s);
	   System.out.println(msg);
		}
	}