package File_handaling;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFile {

	public static void main(String[] args) throws IOException {

		FileInputStream file = new FileInputStream(
				"C:\\Users\\PC\\eclipse-workspace\\SeleniumWebdriver\\target\\Export.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(file);

		XSSFSheet sheet = workbook.getSheet("Sheet1");

		int totalRows = sheet.getLastRowNum();

		int totalcell = sheet.getRow(1).getLastCellNum();

		System.out.println("Rows : " + totalRows);
		System.out.println("Cell : " + totalcell);
	}

}
