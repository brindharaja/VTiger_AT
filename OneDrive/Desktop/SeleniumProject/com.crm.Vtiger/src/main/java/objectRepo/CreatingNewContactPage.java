package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.SeleniumUtility;

public class CreatingNewContactPage {
	
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastName;
	
	@FindBy(xpath="//input[@name='title']")
	private WebElement title;
	
	@FindBy(xpath="//input[@name='department']")
	private WebElement department;
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement email;
	
	@FindBy(xpath="//input[@name='mobile']")
	private WebElement mobile;
	
	@FindBy(xpath="//input[@name='mailingcity']")
	private WebElement mailingCity;
	
	@FindBy(xpath="//input[@name='mailingstate']")
	private WebElement mailingState;
	
	@FindBy(xpath="//input[@name='mailingcountry']")
	private WebElement mailingCountry;
	
	@FindBy(xpath="//input[@class='crmButton small save']")
	private WebElement saveBtn;
	
	@FindBy(xpath="//input[@value='Cancel  ']")
	private WebElement cancelBtn;
	
	public CreatingNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getDepartment() {
		return department;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getMailingCity() {
		return mailingCity;
	}

	public WebElement getMailingState() {
		return mailingState;
	}

	public WebElement getMailingCountry() {
		return mailingCountry;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCancelBtn() {
		return cancelBtn;
	}
	
	/**
	 * this is a method to create new contact
	 * @param firstName
	 * @param lastName
	 * @param Title
	 */
	public void creatingNewContactsPage(String firstName,String lastName,String Title) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getTitle().sendKeys(Title);
		getSaveBtn().click();
	}
	
	/**
	 * this is a method to create new contact
	 * @param lastName
	 * @param department
	 * @param email
	 * @param mobile
	 */
	public void creatingNewContactsPage(String lastName,String department,String email,String mobile) {
		getLastName().sendKeys(lastName);
		getDepartment().sendKeys(department);
		getEmail().sendKeys(email);
		getMobile().sendKeys(mobile);
		getSaveBtn().click();
	}
	
	/**
	 * this is a method to create new contact
	 * @param lastName
	 * @param department
	 * @param email
	 * @param mailingcity
	 * @param mailingstate
	 * @param mailingcountry
	 */
	public void creatingNewContactsPage(String lastName,String department,String email,String mailingcity,String mailingstate,String mailingcountry) {
		getLastName().sendKeys(lastName);
		getDepartment().sendKeys(department);
		getEmail().sendKeys(email);
		getMailingCity().sendKeys(mailingcity);
		getMailingState().sendKeys(mailingstate);
		getMailingCountry().sendKeys(mailingcountry);
		getSaveBtn().click();
	}
}
