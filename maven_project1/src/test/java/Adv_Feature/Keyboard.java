package Adv_Feature;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com/");
		dr.manage().window().maximize();
		WebElement we = dr.findElement(By.xpath("//*[@id=\"user-name\"]"));
		Keys key = Platform.getCurrent().is(Platform.MAC) ? Keys.COMMAND : Keys.CONTROL;
		Actions act = new Actions(dr);
		act.sendKeys(we,"hello! ")
		.keyDown(Keys.CONTROL)
		.sendKeys("acvv")
		.keyUp(Keys.CONTROL)
		.perform();
	}

}
