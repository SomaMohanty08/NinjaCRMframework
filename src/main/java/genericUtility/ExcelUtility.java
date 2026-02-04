package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String toReadDataFromExcelFile(String sheetname, int rownum,int cellnum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis1= new FileInputStream("./src\\test\\resources\\Book1.xlsx");
	    Workbook wb=WorkbookFactory.create(fis1);
		String data = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
		return data;
		
		
	}

}
