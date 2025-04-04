package Adv_Feature;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class demowebshop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr = new ChromeDriver();
		dr.get("https://demowebshop.tricentis.com/");
		
		/*dr.findElement(By.className("ico-register")).click();
		dr.findElement(By.className("forcheckbox")).click();
		dr.findElement(By.name("FirstName")).sendKeys("Vigneshwar");
		dr.findElement(By.name("LastName")).sendKeys("Duraisamy");
		dr.findElement(By.id("Email")).sendKeys("vignsukuna@gmail.com");
		dr.findElement(By.id("Password")).sendKeys("123456");
		dr.findElement(By.id("ConfirmPassword")).sendKeys("123456");
		dr.findElement(By.id("register-button")).click();*/
	//	dr.findElement(By.className("button-1 register-continue-button")).click();
		dr.findElement(By.className("ico-login")).click();
		dr.findElement(By.id("Email")).sendKeys("vigneshsukuna@gmail.com");
		dr.findElement(By.id("Password")).sendKeys("123456");
		dr.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		//dr.findElement(By.name("pollanswers-1")).click();
		//dr.findElement(By.xpath("//input[@class = 'button-2 product-box-add-to-cart-button']")).click();
		dr.findElement(By.xpath("//div[@class='block block-category-navigation']/div[2]//a[@href='/books']")).click();
		WebElement we1 = dr.findElement(By.id("products-orderby"));
		Select sel = new Select(we1);
	//	sel.selectByIndex(3);
		sel.selectByContainsVisibleText("Created on");
		
		WebElement we2 = dr.findElement(By.name("products-pagesize"));
		Select sel2 = new Select(we2);
		sel2.selectByContainsVisibleText("12");
		
		WebElement we3 = dr.findElement(By.name("products-viewmode"));
		Select sel3 = new Select(we3);
		sel3.selectByContainsVisibleText("List");

	}

}
