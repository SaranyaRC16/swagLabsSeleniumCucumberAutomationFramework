package com.swaglabs.automation.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	
	private static final String TEST_SHEET_PATH = ".\\src\\test\\resources\\testData\\SwagLabsTestData.xlsx";
	
	public static Object[][] getDataFromExcel(String sheetName) {
		Workbook book;
		Sheet sheet = null;
		try {
			FileInputStream ip = new FileInputStream(TEST_SHEET_PATH);
			try {
				book = WorkbookFactory.create(ip);
				sheet = book.getSheet(sheetName);
			} catch (EncryptedDocumentException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Object data[][] = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
		for(int i=0;i<sheet.getLastRowNum();i++) {
			for(int j=0;j<sheet.getRow(0).getLastCellNum();j++) {
				data[i][j] = sheet.getRow(i+1).getCell(j).toString();
			}
		}
		
		return data;
	}

}
