package com.orangehrm.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReaderUtility {

	public static List<String[]> getSheetData(String filePath, String sheetName) {

//	data variable is defined as a list of arrays of string
		List<String[]> data = new ArrayList<String[]>();

		try (FileInputStream fis = new FileInputStream(filePath); XSSFWorkbook wb = new XSSFWorkbook()) {

			XSSFSheet sheet = wb.getSheet(sheetName);

			if (sheet == null) {
				throw new IllegalArgumentException("Sheet " + sheetName + " doesn't exists");
			}

//			iterate through row 
			for (Row row : sheet) {
				if (row.getRowNum() == 0) {
					continue;
				}

//				Read excel file
				List<String> rowData = new ArrayList<>();
				for (Cell cell : row) {
					rowData.add(getCellValue(cell));
				}
//				convert row data to String[]
				data.add(rowData.toArray(new String[0]));

			}

		} catch (IOException e) {

			e.printStackTrace();

		}
		return data;

	}

	public static String getCellValue(Cell cell) {

		if (cell == null) {
			return "";
		}

		switch (cell.getCellType()) {

		case STRING:
			return cell.getStringCellValue();
		case NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				return cell.getDateCellValue().toString();
			}
			return String.valueOf((int) cell.getNumericCellValue());
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		default:
			return "";

		}

	}

}
