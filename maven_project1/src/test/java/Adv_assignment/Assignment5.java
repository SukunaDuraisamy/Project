package Adv_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment5 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://jqueryui.com/selectmenu/");
		dr.manage().window().maximize();
		
		WebElement we1 = dr.findElement(By.xpath("//iframe[@class='demo-frame']"));
		dr.switchTo().frame(we1);
				
		dr.findElement(By.className("ui-selectmenu-text")).click();
		dr.findElement(By.xpath("//div[@id='ui-id-2']")).click();
		System.out.println("Speed is selected!");
		
		dr.findElement(By.xpath("//span[@id='number-button']")).click();
		dr.findElement(By.xpath("//div[@id='ui-id-9']")).click();
		System.out.println("Number is selected!");
	}

}
