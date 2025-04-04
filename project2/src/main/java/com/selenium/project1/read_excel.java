package com.selenium.project1;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class read_excel {
int lastrownum,lstcellnum;
public static void main(String[]args) throws IOException
{
	String filename="data.xlsx";
	String sheetname="Sheet1";
	
	FileInputStream fis = new FileInputStream(filename);
	
	try (XSSFWorkbook wb = new XSSFWorkbook(fis)) {
		XSSFSheet sh = wb.getSheet(sheetname);
		
		XSSFRow r = sh.getRow(0);
		XSSFCell cell = r.getCell(1); // read the input
		String s = cell.getStringCellValue();
		System.out.println("The word in cell: "+s);
	}
	
}

}