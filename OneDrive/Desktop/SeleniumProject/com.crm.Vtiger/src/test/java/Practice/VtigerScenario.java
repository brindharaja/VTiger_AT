package Practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertiesUtility;
import GenericUtility.SeleniumUtility;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;

public class VtigerScenario {
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		PropertiesUtility putil=new PropertiesUtility();
		SeleniumUtility sutil=new SeleniumUtility();
		String url=putil.getDataFromProperties("url");
		String username=putil.getDataFromProperties("username");
		String password=putil.getDataFromProperties("password");
		sutil.implicitWait(driver, 15);
		sutil.maximizeWindow(driver);
		sutil.accessApplication(driver, url);
//		LoginPage loginPage=new LoginPage(driver);
//		loginPage.loginToApplication(username, password);
//		HomePage homepage=new HomePage(driver);
//		homepage.clickOnContactsMenu();
//		ContactsPage contactpage=new ContactsPage(driver);
//		contactpage.clickCreateNewContact();
//		ExcelUtility excel=new ExcelUtility();
//		String firstName=excel.getSingleCellDataFromExcel("Contacts", 1, 1);
//		String lastName=excel.getSingleCellDataFromExcel("Contacts", 1, 2);
//		String title=excel.getSingleCellDataFromExcel("Contacts", 1, 3);
//		CreatingNewContactPage newContact=new CreatingNewContactPage(driver);
//		newContact.creatingNewContactsPage(firstName,lastName,title);
	}
}
