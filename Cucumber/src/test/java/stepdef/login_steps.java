package stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_steps{
	 
    WebDriver dr;
	@Given("Login page is displayed")
	public void login_page_is_displayed() {

		dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com");
		System.out.println("The login page is displayed");
	}
	
	@When("User enters valid username and password")
	public void user_enters_valid_username_and_password() {
		dr.findElement(By.id("user-name")).sendKeys("standard_user");
		dr.findElement(By.id("password")).sendKeys("secret_sauce");
	    System.out.println("Username and password");
	  	}
	
	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
		System.out.println("Login");
		dr.findElement(By.id("login-button")).click();
	}

	@Then("Product page is displayed")
	public void product_page_is_displayed() {
		System.out.println("Product page");
		String title = dr.findElement(By.xpath("//span[@class='title']")).getText();
		Assert.assertEquals("Products", title);
	}
	
	
}
