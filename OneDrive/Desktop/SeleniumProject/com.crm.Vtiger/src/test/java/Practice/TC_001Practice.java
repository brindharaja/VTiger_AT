package Practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import GenericUtility.*;
import objectRepo.*;



public class TC_001Practice extends BaseClass{

	@Test
	public void m1() throws IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep = new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();

		String fName=eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
		String lName=eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
		String company=eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		cnlp.creatingNewLeadsPage(fName, lName, company);
	}
}
