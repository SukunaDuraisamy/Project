package Frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JqueryCheckboxradio {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://jqueryui.com/checkboxradio/");
		WebElement we1 = dr.findElement(By.xpath("//iframe[@class='demo-frame']"));
		dr.switchTo().frame(we1);
		dr.findElement(By.xpath("//div[@class='widget']/fieldset[1]/label[@for='radio-1']/span[1]")).click();
		dr.findElement(By.xpath("//div[@class='widget']/fieldset[2]/label[@for='checkbox-1']")).click();
		dr.findElement(By.xpath("//div[@class='widget']/fieldset[2]/label[@for='checkbox-2']")).click();
		dr.findElement(By.xpath("//div[@class='widget']/fieldset[2]/label[@for='checkbox-3']")).click();
	
	}

}
