package Adv_Feature;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException  {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.saucedemo.com/");
		
		TakesScreenshot ss = ((TakesScreenshot)dr);
		File srcf = ss.getScreenshotAs(OutputType.FILE);
		File desc = new File("C:\\Users\\sukuna.duraisamy\\Documents\\Sukuna Duraisamy\\kowsi.png");
		FileUtils.copyFile(srcf, desc);
	}

}
