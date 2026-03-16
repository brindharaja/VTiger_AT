package Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import GenericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility eutil=new ExcelUtility();
		String value=eutil.getSingleCellDataFromExcel("Cars", 0, 2);
		System.out.println(value);
		String value1=eutil.getSingleCellDataFromExcel("Cars", 3, 2);
		System.out.println(value1);
	}
}
