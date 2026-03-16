package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC_002 extends BaseClass{
	
	@Test(groups={"Smoke"})
	public void LE_002() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		CreatingNewLeadPage clp = new CreatingNewLeadPage(driver);
		String lName = eUtil.getSingleCellDataFromExcel("Leads", 4, 1);
		String company = eUtil.getSingleCellDataFromExcel("Leads", 4, 2);
		String title = eUtil.getSingleCellDataFromExcel("Leads", 4, 3);
		String lSource = eUtil.getSingleCellDataFromExcel("Leads", 4, 4);
		String no_of_emp = eUtil.getSingleCellDataFromExcel("Leads", 4, 5);
		clp.creatingNewLeadsPage(lName, company, title, lSource, no_of_emp);
	}

}
