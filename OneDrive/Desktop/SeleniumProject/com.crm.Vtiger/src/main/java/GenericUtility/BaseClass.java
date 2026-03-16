package GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.*;

import org.testng.annotations.Parameters;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass {

	public static WebDriver Driver;
	public ExcelUtility eUtil = new ExcelUtility();
	public SeleniumUtility sUtil = new SeleniumUtility();
	public PropertiesUtility pUtil = new PropertiesUtility();
	public WebDriver driver;

	@BeforeSuite(alwaysRun=true)
	public void bsConfig() {
		System.out.println("Create DB Connection");
	}

	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void bcConfig(@Optional("chrome") String BROWSER) throws IOException {
		if(BROWSER.equals("chrome")) 
			driver=new ChromeDriver();
		else if(BROWSER.equals("edge"))
			driver=new EdgeDriver();
		else if(BROWSER.equals("firefox"))
			driver=new FirefoxDriver();
		else if(BROWSER.equals("safari"))
			driver=new SafariDriver();
		else
			driver=new ChromeDriver();
		Driver=driver;
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		String url = pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, url);
		System.out.println("Browser launched successfully");
	}

	@BeforeMethod(alwaysRun=true)
	public void bmConfig() throws IOException {
		String un = pUtil.getDataFromProperties("username");
		String pw = pUtil.getDataFromProperties("password");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginToApplication(un, pw);
		System.out.println("Login done Successfully");
	}

	@AfterMethod(alwaysRun=true)
	public void amConfig() {
		HomePage homePage = new HomePage(driver);
		homePage.logoutOperation();
		System.out.println("Logout done Successfully");
	}

	@AfterClass(alwaysRun=true)
	public void acConfig() {
		driver.quit();
		System.out.println("Browser closed Successfully");
	}

	@AfterSuite(alwaysRun=true)
	public void asConfig() {
		System.out.println("DB Connection closed");
	}

}
