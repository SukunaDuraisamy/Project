package Adv_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment2
{
	public static void main(String[]args)
	{
		WebDriver dr = new ChromeDriver();
		dr.get("https://practice.expandtesting.com/drag-and-drop");
		dr.manage().window().maximize();
		
		Actions act = new Actions(dr);
		WebElement we = dr.findElement(By.xpath("//div[@id='column-a']"));
		WebElement we2 = dr.findElement(By.xpath("//div[@id='column-b']"));
		act.dragAndDrop(we, we2).perform();
		System.out.println("Drag and Drop");
	}
}