package Adv_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment8 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com/");
		dr.manage().window().maximize();
		
		dr.findElement(By.id("user-name")).sendKeys("standard_user");
	    dr.findElement(By.id("password")).sendKeys("secret_sauce");
	    
		WebElement login = dr.findElement(By.id("login-button"));
	    JavascriptExecutor js = (JavascriptExecutor)dr;
	   
	    js.executeScript("arguments[0].click();", login);
	}
}