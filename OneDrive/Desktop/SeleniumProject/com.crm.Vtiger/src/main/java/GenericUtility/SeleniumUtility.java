package GenericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;


public class SeleniumUtility {
	
	/**
	 * this is a generic method to access a web application
	 * @param driver
	 * @param url
	 */
	public void accessApplication(WebDriver driver,String url){
		driver.get(url);
	}
	
	/** 
	 * this is generic method to access a maximize the window
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver){
		driver.manage().window().maximize();	
	}
	
	/*
	 * Implicit Wait
	 */
	public void implicitWait(WebDriver driver,int maxTime){
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	/*
	 * Handling mouse actions
	 */
	public void mouseHoveringAction(WebDriver driver,WebElement element){
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	/*
	 * Double Click 
	 */
	public void doubleClickAction(WebDriver driver,WebElement element){
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}

	/*
	 * DropDown By value
	 */
	public void selectOptionByValue(WebElement dropdownEle,String value){
		Select sel=new Select(dropdownEle);
		sel.selectByValue(value);
	}
	
	/*
	 * DropDown By Visible text
	 */
	public void selectOptionByVisibleText(WebElement dropdownEle,String visibleText){
		Select sel=new Select(dropdownEle);
		sel.selectByVisibleText(visibleText);
	}
	
	/*Accept Alert*/
	public void acceptAlert(WebDriver driver){
		driver.switchTo().alert().accept();
	}

	/*Cancel Alert*/
	public void cancelAlert(WebDriver driver){
		driver.switchTo().alert().dismiss();
	}
	
	/*
	 * ScreenShot page
	 */
	public String captureScreenshot(WebDriver driver,String screenshotName) throws IOException {
		 TakesScreenshot ts=(TakesScreenshot)driver;
		 File src=ts.getScreenshotAs(OutputType.FILE);
		 File dest=new File(".\\Screenshots\\"+screenshotName+".png");
		 Files.copy(src, dest);
		 return dest.getAbsolutePath();
	 }


}