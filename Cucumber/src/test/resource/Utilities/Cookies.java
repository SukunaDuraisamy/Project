package Utilities;

import org.openqa.selenium.Cookie;

public class Cookies extends common_methods{

	public static void addcookie(String cname,String cvalue)
	{
		Cookie c = new Cookie(cname,cvalue);
		dr.manage().addCookie(c);
	}
	
	public static void displaycookie()
	{
		for(Cookie c :dr.manage().getCookies())
		{
			System.out.println("Name: "+c.getName()+" Value: "+c.getValue());
		}
	}
	
	public static void deleteCookie(String name)
	{
		dr.manage().deleteCookieNamed(name);
	}
	
	public static void main(String[]args)
	{
		launch_chrome("https://www.flipkart.com");
		addcookie("UserSession","123456");
		addcookie("Place","Bangalore");
		addcookie("Page","Products Page");
		
		displaycookie();
		
		deleteCookie("Place");
		
		if(dr.manage().getCookieNamed("Place") == null)
		{
			System.out.println("Cookie is deleted!");
		}
		else
		{
			System.out.println("Cookie not deleted!");
		}
		if(dr.manage().getCookieNamed("Page") == null)
		{
			System.out.println("Cookie is deleted!");
		}
		else
		{
			System.out.println("Cookie not deleted!");
		}
	}
}
