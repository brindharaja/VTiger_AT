package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(GenericUtility.ListenersImplementation.class)
public class TC_001 extends BaseClass {

	@Test(groups= {"Regression","Sanity"}, retryAnalyzer=GenericUtility.RetryAnalyzerImplementation.class)
	public void LE_001() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		Assert.fail();
		CreatingNewLeadPage clp = new CreatingNewLeadPage(driver);
		String firstName = eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
		String lastName = eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
		String company = eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
		clp.creatingNewLeadsPage(firstName, lastName, company);
	}
}
