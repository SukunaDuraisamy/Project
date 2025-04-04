package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class expWait1
{
	public static void main(String[]args)
	{
		WebDriver dr = new ChromeDriver();
		dr.get("https://the-internet.herokuapp.com/dynamic_controls");
		
		WebDriverWait wt = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we = wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='checkbox-example']//button")));
		we.click();
		System.out.println("Remove is clicked!");
		
		
		WebDriverWait wt2 = new WebDriverWait(dr,Duration.ofMillis(9000));
		WebElement We2 = wt2.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='checkbox-example']//button")));		
		We2.click();
		System.out.println("Add button is clicked!");
		
		WebDriverWait wt3 = new WebDriverWait(dr,Duration.ofMillis(9000));
		WebElement We3 = wt3.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/input[@id='checkbox']")));		
		We3.click();
		System.out.println("Checkbox is clicked!");
	}
}