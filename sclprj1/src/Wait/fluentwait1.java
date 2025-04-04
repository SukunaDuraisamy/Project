package Wait;

import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class fluentwait1 {
	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://the-internet.herokuapp.com/dynamic_controls");
		Wait<WebDriver> wd = new FluentWait<WebDriver>(dr)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
				
		WebElement we = wd.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='input-example']//button")));
		we.click();
		System.out.println("Enable is clicked!");
		
		WebElement we2 = wd.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='input-example']//input")));
		we2.sendKeys("Sukuna Duraisamy!");
		System.out.println("Text is entered!");
	}
}