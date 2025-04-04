package Adv_assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assignment7 {
@Test
	public void test1() {
	WebDriver dr = new ChromeDriver();
	dr.get("https://jqueryui.com/checkboxradio/");
	dr.manage().window().maximize();
	
	String str = dr.getTitle();
	System.out.println("Title: "+str);
	
	Assert.assertTrue(str.contains("Checkbox"));

	}

}
