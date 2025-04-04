package com.selenium.project1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class insert_excel {
int lastrownum,lstcellnum;
public static void main(String[]args) throws IOException
{
	String filename="data.xlsx";
	String sheetname="Sheet1";
	
	FileInputStream fis = new FileInputStream(filename);
	XSSFWorkbook wb = new XSSFWorkbook(fis);
	XSSFSheet sh = wb.getSheet(sheetname);
	
	XSSFRow r = sh.getRow(0);
	
	XSSFCell cell1 = r.createCell(2);
	cell1.setCellValue("Duraisamy");
	
	FileOutputStream fos = new FileOutputStream(filename);
	wb.write(fos);
	fos.close();
	wb.close();	
}
}