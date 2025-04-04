package Alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class alertProgram {

	public static void main(String[] args) {
		WebDriver dr = new EdgeDriver();
		dr.get("https://demoqa.com/alerts");
		WebElement we = dr.findElement(By.xpath("//button[@id = 'alertButton']"));
		we.click();
		
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		Alert a = dr.switchTo().alert();
		String alt_msg = a.getText();
		System.out.println("Alert Message: "+alt_msg);
		a.accept();
		
		WebElement we1 = dr.findElement(By.xpath("//button[@id='timerAlertButton']"));
		we1.click();
		
		try
		{
			Thread.sleep(5000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		Alert a1 = dr.switchTo().alert();
		String alt_msg1 = a.getText();
		System.out.println("Alert Message: "+alt_msg1);
		a1.accept();
		
		
		WebElement we2 = dr.findElement(By.xpath("//button[@id='confirmButton']"));
		we2.click();
		
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		Alert a2 = dr.switchTo().alert();
		String alt_msg2 = a.getText();
		System.out.println("Alert Message: "+alt_msg2);
		//a2.accept();
		a2.dismiss();
		
		WebElement we3 = dr.findElement(By.xpath("//button[@id='promtButton']"));
		we3.click();
		
		
		
		Alert a3 = dr.switchTo().alert();
		String alt_msg3 = a.getText();
		System.out.println("Alert Message: "+alt_msg3);
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		a3.accept();
	
	}

}
