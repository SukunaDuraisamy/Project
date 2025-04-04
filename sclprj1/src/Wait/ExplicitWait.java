package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://demowebshop.tricentis.com/");
		
		WebDriverWait wt = new WebDriverWait(dr,Duration.ofMillis(2000));
		WebElement we = wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='block block-category-navigation']/div[2]//a[@href='/books']")));
		we.click();
	}
}