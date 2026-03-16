package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_004 extends BaseClass{
	
	@Test(groups={"regression"})
	public void CO_001() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp=new ContactsPage(driver);
		cp.clickCreateNewContact();
		CreatingNewContactPage ncp=new CreatingNewContactPage(driver);
		String fName = eUtil.getSingleCellDataFromExcel("Contacts", 1, 1);
		String lName = eUtil.getSingleCellDataFromExcel("Contacts", 1, 2);
		String title = eUtil.getSingleCellDataFromExcel("Contacts", 1, 3);
		ncp.creatingNewContactsPage(fName, lName, title);
		
		
	}
}
