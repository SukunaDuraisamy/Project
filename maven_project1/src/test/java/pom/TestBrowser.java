package pom;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class TestBrowser {
	WebDriver dr;
	login_page lp;
	product_page pp;
	String[][] testdata;

@BeforeMethod
public void bm()
{
	dr = new ChromeDriver();
	dr.get("https://www.saucedemo.com/");
	lp = new login_page(dr);
	pp = new product_page(dr);
}

@BeforeClass()
public void bc() throws IOException
{
	String filename = "readexcel.xlsx";
	String sheetname = "Sheet1";
	FileInputStream fis = new FileInputStream(filename);
	XSSFWorkbook wb = new XSSFWorkbook(fis);
	XSSFSheet sheet = wb.getSheet(sheetname);
	int row = sheet.getPhysicalNumberOfRows();
	int column = sheet.getRow(0).getPhysicalNumberOfCells();
	testdata = new String[row-1][column];
	for(int i=1;i<row;i++)
	{
		XSSFRow r = sheet.getRow(i);
		for(int j=0;j<column;j++)
		{
			XSSFCell cell = r.getCell(j);
			testdata[i-1][j] = cell.getStringCellValue();
		}
		
	}
	wb.close();
	
}
@DataProvider(name = "login")
public Object[][] getData()
{
	return testdata;

}


@AfterMethod
public void am() {
	dr.close();
}

@Test(dataProvider = "login")
public void test1(String name,String psw)
{
	
	lp.name(name);
	System.out.println(name+" "+psw);
	lp.pswd(psw);
	lp.login();
	String atitle = pp.get_title();
	Assert.assertEquals("Products", atitle);
}

@Test(dataProvider = "login")
public void test2(String name,String psw)
{
	lp.name(name);
	lp.pswd(psw);
	lp.login();
	String atitle = pp.get_title();
	Assert.assertEquals("Products1", atitle);
}
}
