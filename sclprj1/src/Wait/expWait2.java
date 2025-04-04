package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class expWait2 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://the-internet.herokuapp.com/dynamic_controls");
		
		WebDriverWait wt = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we = wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='input-example']//button")));
		we.click();
		System.out.println("Enable is clicked!");

		WebDriverWait wt1 = new WebDriverWait(dr,Duration.ofMillis(4000));
		WebElement we1 = wt1.until(ExpectedConditions.elementToBeClickable(By.xpath("//form[@id='input-example']//input")));
		we1.sendKeys("Sukuna Duraisamy");
		System.out.println("Text is entered!");
	}

}
