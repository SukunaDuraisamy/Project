package Adv_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment3 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://practice.expandtesting.com/large");

		dr.manage().window().maximize();
		WebElement we = dr.findElement(By.xpath("//tr[@class='row-20']//td[10]"));
		System.out.println("Output: "+we.getText());
	}

}
