package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_006 extends BaseClass{

	@Test(groups={"Smoke"})
	public void CO_003() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp=new ContactsPage(driver);
		cp.clickCreateNewContact();
		CreatingNewContactPage ncp=new CreatingNewContactPage(driver);
		String lName=eUtil.getSingleCellDataFromExcel("Contacts", 7, 1);
		String dept=eUtil.getSingleCellDataFromExcel("Contacts", 7, 2);
		String email=eUtil.getSingleCellDataFromExcel("Contacts", 7, 3);
		String mCity=eUtil.getSingleCellDataFromExcel("Contacts", 7, 4);
		String mState=eUtil.getSingleCellDataFromExcel("Contacts", 7, 5);
		String mCountry=eUtil.getSingleCellDataFromExcel("Contacts", 7, 6);
		ncp.creatingNewContactsPage(lName, dept, email, mCity, mState, mCountry);
	}
}
