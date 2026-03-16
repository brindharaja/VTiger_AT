package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.SeleniumUtility;

public class CreatingNewLeadPage {

	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastName;
	
	@FindBy(xpath="//input[@name='company']")
	private WebElement company;
	
	@FindBy(xpath="//input[@name='designation']")
	private WebElement designation;
	
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement leadsource;
	
	@FindBy(xpath="//input[@name='noofemployees']")
	private WebElement no_of_employees;
	
	@FindBy(xpath="//input[@name='phone']")
	private WebElement phone;
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement email;
	
	@FindBy(xpath="//input[@name='state']")
	private WebElement state;
	
	@FindBy(xpath="//input[@name='country']")
	private WebElement country;
	
	@FindBy(xpath="//input[@class='crmButton small save']")
	private WebElement saveBtn;
	
	@FindBy(xpath="//input[@value='Cancel  ']")
	private WebElement cancelBtn;
	
	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getCompany() {
		return company;
	}

	public WebElement getDesignation() {
		return designation;
	}

	public WebElement getLeadsource() {
		return leadsource;
	}

	public WebElement getNo_of_employees() {
		return no_of_employees;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getState() {
		return state;
	}

	public WebElement getCountry() {
		return country;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCancelBtn() {
		return cancelBtn;
	}
	
	
	/**
	 * this is a method to create new lead
	 * @param firstName
	 * @param lastName
	 * @param company
	 */
	public void creatingNewLeadsPage(String firstName,String lastName,String company) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getCompany().sendKeys(company);
		getSaveBtn().click();
	}
	
	/**
	 * this is a method to create new lead
	 * @param lastName
	 * @param company
	 * @param title
	 * @param leadSource
	 * @param noOfEmployees
	 */
	public void creatingNewLeadsPage(String lastName,String company,String title,String leadSource,String noOfEmployees) {
		getLastName().sendKeys(lastName);
		getCompany().sendKeys(company);
		getDesignation().sendKeys(title);
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.selectOptionByVisibleText(getLeadsource(), leadSource);
		getNo_of_employees().sendKeys(noOfEmployees);
		getSaveBtn().click();
	}
	
	/**
	 * this is a method to create new lead
	 * @param lastName
	 * @param company
	 * @param noOfEmployees
	 * @param mobile
	 * @param email
	 * @param state
	 * @param country
	 */
	public void creatingNewLeadsPage(String lastName,String company,String noOfEmployees,String mobile,String email,String state,String country) {
		getLastName().sendKeys(lastName);
		getCompany().sendKeys(company);
		getNo_of_employees().sendKeys(noOfEmployees);
		getPhone().sendKeys(mobile);
		getEmail().sendKeys(email);
		getState().sendKeys(state);
		getCountry().sendKeys(country);
		getSaveBtn().click();
	}
	
	
}
