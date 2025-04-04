package Testng;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class jse1 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor jse = (JavascriptExecutor) dr;
		jse.executeScript("window.scrollBy(0, 400)");
	}

}
