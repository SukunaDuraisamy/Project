package Adv_Feature;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;
public class factoryExample {
private String browser;
WebDriver dr;
public factoryExample(String browser)
{
	this.browser = browser;
}

@Test
public void test()
{
	switch(browser)
	{
	case "Chrome":
		System.out.println("Running on the Browser: "+browser);
		dr = new ChromeDriver();
		break;
	
	case "Edge":
		System.out.println("Running on the Browser: "+browser);
		dr = new EdgeDriver();
		break;
		
	case "Firefox":
		System.out.println("Running on the Browser: "+browser);
		dr = new FirefoxDriver();
		break;
}
}

@AfterMethod
public void after()
{
	dr.get("https://www.saucedemo.com/");
	dr.findElement(By.id("user-name")).sendKeys("standard_user");
	dr.findElement(By.id("password")).sendKeys("secret_sauce");
	dr.findElement(By.name("login-button")).click();
}

@Factory
public static Object[] factoryMethod()
{
	Object []bw = {
			new factoryExample("Chrome"),
			new factoryExample("Edge"),
			new factoryExample("Firefox")
	};
	return bw;
}
}