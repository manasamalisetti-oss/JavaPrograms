package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperationExample {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream excelTestDataFile = new FileInputStream("C:\\Users\\manas\\OneDrive\\Desktop\\My Java Workspace\\CoreJava\\src\\com\\ExcelOperations\\Database.xlsx");
		
		XSSFWorkbook excelWorkbook = new XSSFWorkbook(excelTestDataFile);
		XSSFSheet  workbookSheet = excelWorkbook.getSheet("Sheet1");
		XSSFRow sheetOfRow = workbookSheet.getRow(4);
		XSSFCell rowOfCell = sheetOfRow.getCell(1);
		String testData = rowOfCell.getStringCellValue();
		System.out.println(testData);
	}

}
