package Utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;


public class RelativeLocatorExample 
{
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com/");
		
		By email = RelativeLocator.with(By.tagName("input")).above(By.id("password"));
		dr.findElement(email).sendKeys("standard_user");
		
		By password = RelativeLocator.with(By.tagName("input")).below(By.id("user-name"));
		dr.findElement(password).sendKeys("secret_sauce");

	//	dr.findElement(By.id("login-button")).click();
	}
}