package stepdef;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_steps_4 extends Utilities.common_methods {

	@When("User is on home page")
	public void login1()
	{
		dr.findElement(By.className("ico-login")).click();
		System.out.println("User click on the login button");
	}
	
	@When("Enter the email and password")
	public void details1()
	{
		dr.findElement(By.name("Email")).sendKeys("vigneshsuku@gmail.com");
		dr.findElement(By.name("Password")).sendKeys("123456");
		System.out.println("User details");
	}
	
	@When("User click login button")
	public void log()
	{
		dr.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		System.out.println("The button is clicked");
	} 
	
	@When("Registeration is success")
	public void success()
	{
		String st = dr.findElement(By.xpath("//div[@class='header-links']//a[@href='/customer/info']")).getText();
	//	assert.ass
		System.out.println("Registration successfull");
	}
	
	@When("User add items to cart")
	public void Item_cart()
	{
		dr.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[3]/div/div[2]/div[3]/div[2]/input")).click();
		
		dr.findElement(By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[1]/a")).click();
		System.out.println("Books");
		
		dr.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[1]/div/div[2]/div[3]/div[2]/input")).click();
		System.out.println("Book added");
		System.out.println("Added 2 item to the cart");
		
		dr.findElement(By.xpath("//*[@id=\"topcartlink\"]/a/span[1]")).click();
		System.out.println("The shopping cart is displayed");
		
		dr.findElement(By.xpath("//input[@name='continueshopping']")).click();
		System.out.println("Continue shipping");
		
		dr.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[5]/div/div[2]/div[3]/div[2]/input")).click();
		System.out.println("Add to cart");
		
		dr.findElement(By.xpath("//a[@href='/cart']//span[@class='cart-label']")).click();
		System.out.println("Redirect to shopping cart");
		
	}
	
	@When("user delete the product")
	public void delete()
	{
		dr.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/table/tbody/tr[1]/td[1]/input")).click();
		System.out.println("Delete");
		
		dr.findElement(By.name("updatecart")).click();
		System.out.println("Update cart");
	
		dr.findElement(By.xpath("//table[@class ='cart']/tbody/tr[1]/td[5]/input")).clear();
		dr.findElement(By.xpath("//table[@class ='cart']/tbody/tr[2]/td[5]/input")).clear();
		dr.findElement(By.xpath("//table[@class ='cart']/tbody/tr[1]/td[5]/input")).sendKeys("4");
		dr.findElement(By.xpath("//table[@class ='cart']/tbody/tr[2]/td[5]/input")).sendKeys("1");
	}
	
	@When("User views the cart")
	public void view_cart()
	{
		WebElement we2 = dr.findElement(By.id("CountryId"));
		Select sel2 = new Select(we2);
		sel2.selectByContainsVisibleText("India");
		System.out.println("The country is selected");
		
		dr.findElement(By.name("ZipPostalCode")).sendKeys("560059");
		System.out.println("Pin is entered");
		
		dr.findElement(By.name("estimateshipping")).click();
		System.out.println("Estimation is done");
		
		dr.findElement(By.xpath("//input[@id='termsofservice']")).click();
		System.out.println("Agreement");
		
		dr.findElement(By.id("checkout")).click();
		System.out.println("Checkout");
	}
	
	@When("user enter the details")
	public void user_detail()
	{
//		WebElement we = dr.findElement(By.name("BillingNewAddress.CountryId"));
//		Select sel= new Select(we);
//		sel.selectByIndex(3);
		
//		dr.findElement(By.name("BillingNewAddress.City")).sendKeys("Bangalore");
//		
//		dr.findElement(By.name("BillingNewAddress.Address1")).sendKeys("Staygrand pg");
//		
//		dr.findElement(By.xpath("//*[@id=\"BillingNewAddress_ZipPostalCode\"]")).sendKeys("654321");
//		
//		dr.findElement(By.name("BillingNewAddress.PhoneNumber")).sendKeys("7894561230");
//
//		WebElement web = dr.findElement(By.xpath("//div[@id='billing-buttons-container']//input"));
//		web.click();
//		
//		Alert a = dr.switchTo().alert();
//		String alt_msg = a.getText();
//		System.out.println("Alert Message: "+alt_msg);
//		a.dismiss();
	
		dr.findElement(By.xpath("//div[@id='billing-buttons-container']//input")).click();
		System.out.println("Address confirmation");
		
		WebDriverWait wt = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we = wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='shipping-buttons-container']//input")));
		we.click();
		System.out.println("Shipping Address");
		
		WebDriverWait wt1 = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we1 = wt1.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='shipping-method-buttons-container']//input")));
		we1.click();
		System.out.println("Shipping Method");
		
		WebDriverWait wt2 = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we2 = wt2.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='payment-method-buttons-container']//input")));
		we2.click();
		System.out.println("Payment Method");
		
		WebDriverWait wt3 = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we3 = wt3.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='payment-info-buttons-container']//input")));
		we3.click();
		System.out.println("Click the confirmation button");
	}
		
	@When("click checkout")
	public void checkOut()
	{
		WebDriverWait wt3 = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we3 = wt3.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='confirm-order-buttons-container']//input")));
		we3.click();
		System.out.println("Success message");
	}
	
	@Then("order is placed")
	public void order()
	{
		WebDriverWait wt3 = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we3 = wt3.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='buttons']")));
		we3.click();
		System.out.println("Order Placed");
		dr.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/div[2]/input")).click();
	}
}