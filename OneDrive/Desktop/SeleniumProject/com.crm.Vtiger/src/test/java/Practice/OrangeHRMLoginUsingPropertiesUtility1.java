package Practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtility.PropertiesUtility;

public class OrangeHRMLoginUsingPropertiesUtility1 {
	public static void main(String[] args) throws IOException {
		PropertiesUtility pu=new PropertiesUtility();
		String url=pu.getDataFromProperties("url");
		String un=pu.getDataFromProperties("username");
		String pw=pu.getDataFromProperties("password");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(un);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pw);
		driver.findElement(By.xpath("//button[text()=' Login ']")).submit();
		pu.writeDataToProperties("id", "005", "Id created");
	}
}
