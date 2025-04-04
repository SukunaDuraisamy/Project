package Adv_Feature;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard2 {
	public static void main(String[]args)
	{
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.saucedemo.com/");
	
	dr.manage().window().maximize();
	WebElement we = dr.findElement(By.xpath("//*[@id=\"user-name\"]"));
	Keys key = Platform.getCurrent().is(Platform.MAC) ? Keys.COMMAND : Keys.CONTROL;
	Actions act = new Actions(dr);
	
	act.sendKeys(Keys.TAB).sendKeys("standard_user").sendKeys(Keys.TAB).sendKeys("secret_sauce")
	.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).perform();
}
}