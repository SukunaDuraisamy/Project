package Adv_assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment 
{
	public static void main(String[]args)
	{
		WebDriver dr = new ChromeDriver();
		dr.get("https://practice.expandtesting.com/context-menu");
		dr.manage().window().maximize();
		
		Actions a = new Actions(dr);
		WebElement we = dr.findElement(By.xpath("//div[@id='hot-spot']"));
		a.contextClick(we).perform();
		System.out.println("Alert box...!");
		
		Alert alert = dr.switchTo().alert();
		String msg = alert.getText();
		System.out.println("Alert Message: "+msg);
		alert.accept();
	}
}