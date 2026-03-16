package Practice;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;

import GenericUtility.ExcelUtility;

public class FetchingMultipleDataFromeExcelFile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility eutil=new ExcelUtility();
		List<String> al=eutil.getMultipleDataFromeExcel("City", 2, 0);
		System.out.println(al);
	}

}
