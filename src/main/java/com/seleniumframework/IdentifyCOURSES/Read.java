package com.seleniumframework.IdentifyCOURSES;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class Read {
	public static String readExcel(int row, int column) throws IOException {
		String testData=null;
		try {
			String filePath = System.getProperty("user.dir")+"\\src\\test\\resources\\TestData.xlsx";
						FileInputStream file = new FileInputStream(filePath);
			XSSFWorkbook wb = new XSSFWorkbook(file);
			XSSFSheet ws = wb.getSheetAt(0);
			testData = String.valueOf(ws.getRow(row).getCell(column)); 
			wb.close();
		}catch(Exception e)
		{
			System.out.println("Excel Read");
		}
		return testData;
	}
}
