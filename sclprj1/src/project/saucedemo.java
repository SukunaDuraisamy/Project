package project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class saucedemo {
	public static void valid()
	{
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com");
		dr.findElement(By.id("user-name")).sendKeys("standard_user");
		dr.findElement(By.id("password")).sendKeys("secret_sauce");
		dr.findElement(By.id("login-button")).click();
		String s = dr.findElement(By.xpath("//span[@class='title']")).getText();
		System.out.println("The text is "+s);
		if(s.equals("Products"))
		{
			System.out.println("Valid Credentials: Test case - pass");
		}
		else
		{
			System.out.println("Valid Credentials: Test case - fail");
		}
	}
	public static void invalid()
	{
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com");
		dr.findElement(By.id("user-name")).sendKeys("standard_user1");
		dr.findElement(By.id("password")).sendKeys("secret_sauce");
		dr.findElement(By.id("login-button")).click();
		String str = dr.findElement(By.xpath("//div[@class='error-message-container error']")).getText();
		System.out.println("The text is "+str);
		if(str.contains("Epic sadface: Username and password do not match any user in this service"))
		{
			System.out.println("Invalid Credentials: Testcase - pass");
		}
		else
		{
			System.out.println("Invalid Credentials: Testcase - fail");
		}
	}
	public static void main(String[]args)
	{
		saucedemo.valid();
		saucedemo.invalid();
	}
}