package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class TestBrowser {
	WebDriver dr;
login_page lp;
product_page pp;

@BeforeMethod
public void bm()
{
	dr = new ChromeDriver();
	dr.get("https://www.saucedemo.com/");
	lp = new login_page(dr);
	pp = new product_page(dr);
}

@AfterMethod
public void am() {
	dr.close();
}

@Test
public void test1()
{
	lp.name("standard_user");
	lp.pswd("secret_sauce");
	lp.login();
	String atitle = pp.get_title();
	Assert.assertEquals("Products", atitle);
}

@Test
public void test2()
{
	lp.name("standard_user");
	lp.pswd("secret_sauce");
	lp.login();
	String atitle = pp.get_title();
	Assert.assertEquals("Products1", atitle);
}
}
