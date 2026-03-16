package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_005 extends BaseClass{
	@Test(groups={"regression"})
	public void CO_002
	() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp=new ContactsPage(driver);
		cp.clickCreateNewContact();
		CreatingNewContactPage ncp=new CreatingNewContactPage(driver);
		String lName = eUtil.getSingleCellDataFromExcel("Contacts", 4, 1);
		String dept = eUtil.getSingleCellDataFromExcel("Contacts", 4, 2);
		String email = eUtil.getSingleCellDataFromExcel("Contacts", 4, 3);
		String mobile = eUtil.getSingleCellDataFromExcel("Contacts", 4, 4);
		ncp.creatingNewContactsPage(lName, dept, email, mobile);
	}
}
