package com.selenium.project1;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map.Entry;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class StudentMarks {

	static HashMap<Integer,Student1> stud;
	static HashMap<Integer,Student2> stud1;
	public static HashMap<Integer,Student1> read() throws IOException
	{
		String filename="Student.xlsx";
		String sheetname="Sheet1";
		
		FileInputStream fis = new FileInputStream(filename);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheet(sheetname);
		
		stud = new HashMap<>();
		for(Row r : sh)
		{
			if(r.getRowNum() == 0)
			{
				continue;
			}
			
			int sid = (int) r.getCell(0).getNumericCellValue();
			int mat = (int) r.getCell(1).getNumericCellValue();
			int phy = (int) r.getCell(2).getNumericCellValue();
			
			Student1 st = new Student1(sid,mat,phy);
			stud.put(sid, st);
			System.out.println(sid+" "+mat+" "+phy);
		}
		wb.close(); 
		fis.close();
		
		System.out.println("Read Successfully...");
		return stud; 
	}
	
	public static HashMap<Integer,Student2> write() throws IOException
	{
		String filename="Student.xlsx";
		String sheetname="Sheet2";
		FileInputStream fis = new FileInputStream(filename);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheet(sheetname);
		stud1 = new HashMap<>();
		
		for(Entry <Integer,Student1> st : stud.entrySet())
		{
			Student1 s1 = st.getValue();
			int avg = (s1.maths+s1.phy)/2;
			
			for(Row r : sh)
			{
				if(r.getRowNum() == 0)
				{
					continue;
				}
				XSSFRow rw = sh.getRow(1);
				Cell cell1 = rw.createCell(3);
				int sid = (int) r.getCell(0).getNumericCellValue();
				String sname = r.getCell(1).getStringCellValue();
				String sem2 = r.getCell(2).getStringCellValue();
				
				Student2 sts = new Student2(sid,sname,sem2, avg);
				stud1.put(sid, sts);
				
				cell1.setCellValue(avg);
				System.out.println(sts.sid+" "+sts.sname+" "+sts.sem+" "+sts.avg);
				
				break;
				
			}
			
			FileOutputStream fos = new FileOutputStream(filename);
			wb.write(fos);
			}
		wb.close(); 
		fis.close();
		
		System.out.println("Write Successfully...");
		return stud1;
	}
	public int avg(int phy,int mat)
	{
		int avg = (mat+phy)/2;
		return avg;
	}
	public static void main(String[]args) throws IOException
	{
		StudentMarks.read();
		StudentMarks.write();
	}
	}