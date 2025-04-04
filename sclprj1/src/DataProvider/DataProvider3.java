package DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider3 {
	static WebDriver dr = new ChromeDriver();
	static int num=1;
	 String xp1 = "//div[@class='inventory_list']/div[";
	 String xp3 = "]/div[2]//a/div";
	 String full_xp;
	
	@DataProvider(name="tdata")
	public Object[] getData()
	{
		Object[] testdata = new Object[] {"Sauce Labs Backpack","Sauce Labs Bike Light","Sauce Labs Bolt T-Shirt","Sauce Labs Fleece Jacket","Sauce Labs Onesie","Test.allTheThings() T-Shirt (Red)"};
		return testdata;
	}
	
	@BeforeClass
	public void before()
	{
		
		dr.get("https://www.saucedemo.com");
	
	dr.findElement(By.id("user-name")).sendKeys("standard_user");
	dr.findElement(By.id("password")).sendKeys("secret_sauce");
	dr.findElement(By.id("login-button")).click();
	}
	
	
	@Test(dataProvider = "tdata")
	public void test(String ep_name)
	{
		System.out.println("ep_name: "+ ep_name);
		full_xp = xp1+num+xp3;
		String aname = dr.findElement(By.xpath(full_xp)).getText();
		System.out.println("aname : "+ aname);
		Assert.assertEquals(aname, ep_name);
		num++;
	}
	
}
