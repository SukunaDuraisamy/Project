package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class jse2 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://saucedemo.com/");
		JavascriptExecutor jse = (JavascriptExecutor) dr;
		WebElement we = dr.findElement(By.xpath("//*[@id=\"user-name\"]"));
		jse.executeScript("arguments[0].value='standard_user';", we);

	}

}