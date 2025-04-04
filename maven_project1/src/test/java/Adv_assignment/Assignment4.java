package Adv_assignment;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Assignment4 {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://practice.expandtesting.com/slow");
		dr.manage().window().maximize();
		Wait<WebDriver> wd = new FluentWait<WebDriver>(dr)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
		 WebElement we = wd.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[@class='alert alert-info']/strong")));
		System.out.println("Text is: "+we.getText());
	}

}
