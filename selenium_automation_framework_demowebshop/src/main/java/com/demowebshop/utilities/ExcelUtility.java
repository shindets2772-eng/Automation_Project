package com.demowebshop.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public String readCellData(String sheetName, int rowNum, int cellNum) throws FileNotFoundException, IOException {
		XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream(FrameworkConstants.excelFilePath));
		XSSFSheet sheet = workbook.getSheet(sheetName);
		String data = sheet.getRow(rowNum).getCell(cellNum).getStringCellValue();
		workbook.close();
		return data;
	}
	
	public Object[][] getMultipleDataSets(String sheetname) throws FileNotFoundException, IOException {
		XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream
				(FrameworkConstants.excelFilePath));
		XSSFSheet sheet = workbook.getSheet(sheetname);
		int rowCount = sheet.getLastRowNum();
		int ColumnCount = sheet.getRow(0).getLastCellNum();
		Object[][] data = new Object[rowCount][ColumnCount];
		for (int i = 1; i<= rowCount; i++) {
			for(int j=0 ;j< ColumnCount ; j++) {
				data[i-1][j]= sheet.getRow(i).getCell(j).getStringCellValue();
			}
			workbook.close();
		}
		return data;
	}
}
