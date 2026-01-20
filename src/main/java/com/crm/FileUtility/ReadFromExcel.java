package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

	public static void readExcelData(String path,String SheetName,int row,int cell) throws EncryptedDocumentException, IOException{
		
		// public static String readExcelData(String path,String sheetName, int row, int cell)
		FileInputStream fis = new FileInputStream("C:\\Users\\gitanjali\\Desktop.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
	   Sheet sh = wb.getSheet("Sheet1");
	    sh.getRow(row).
	    
	    //String data = sh.getRow(row).getCell(cell).toString();
	    System.out.println();
		
	}
}
