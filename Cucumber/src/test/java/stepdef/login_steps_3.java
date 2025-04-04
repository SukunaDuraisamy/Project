package stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_steps_3 extends Utilities.common_methods{
	
	@When("User click on login")
	public void login()
	{
		dr.findElement(By.className("ico-login")).click();
		System.out.println("User click on the login button");
	}
	
	@When("Enter the \"(.*)\" and \"(.*)\"$")
	public void details(String email, String pswd)
	{
		dr.findElement(By.name("Email")).sendKeys(email);
		dr.findElement(By.name("Password")).sendKeys(pswd);
		System.out.println("Login details");
		
	}
	
	@When("User click the login button")
	public void login_button()
	{
		dr.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
	}
	
	@Then("The application should display the webpage")
	public void home_page()
	{
		String str = dr.findElement(By.xpath("//h2[@class='topic-html-content-header']")).getText();
		Assert.assertEquals(str, "Welcome to our store");
		System.out.println("Home page is displayed");
	}

	
	

}