package Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import GenericUtility.ExcelUtility;

public class WriteDataToExcelFile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility eutil=new ExcelUtility();
		eutil.writeDataToExcelFile("Color", 2, 2, "Red");
	}
}
