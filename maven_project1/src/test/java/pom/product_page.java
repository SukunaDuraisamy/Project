package pom;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class product_page
{
	WebDriver dr ;
	@FindBy(xpath="//span[@class='title']")
	WebElement title;
	
	public product_page(WebDriver dr)
	{
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	public String get_title()
	{
		return title.getText();
	}
		
	public void ss2() throws IOException
	{
		TakesScreenshot ss = ((TakesScreenshot)dr);
		File srcf = ss.getScreenshotAs(OutputType.FILE);
		File desc = new File("C:\\Users\\sukuna.duraisamy\\Documents\\Sukuna Duraisamy\\sreenshot4.png");
		FileUtils.copyFile(srcf, desc);
		System.out.println("Screenshot Taken...!");
	}

}