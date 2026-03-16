package GenericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener{

	JavaUtility jUtil=new JavaUtility();
	String dataTimeStamp=jUtil.getCalendarDetails("dd-MM-yyyy_HH-mm-ss");
	ExtentReports reports ;
	ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" - On Test Start executed");
		
		//creating a field in extent reports
		test=reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" - On Test Success executed");
		
		//logging the status as pass
		test.log(Status.PASS, methodName+" - successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" - On Test Failure executed");
		
		//logging the status as fail
		test.log(Status.FAIL, methodName+" - Failed");
		test.log(Status.INFO, result.getThrowable());
				
		//capturing screenshot		
		String screenshotName=methodName+" - "+dataTimeStamp;
		SeleniumUtility sUtil=new SeleniumUtility();
		try {
			String path=sUtil.captureScreenshot(BaseClass.Driver, screenshotName);
			
			//Attaching screenshot to report
			test.addScreenCaptureFromPath(path);
		}catch(IOException e){
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" - On Test Skipped executed");
		
		//logging the status as skip
		test.log(Status.SKIP, methodName+" - Skipped ");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("On Start executed");
		
		//Configuration of Extent Reports
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\Extent Reports\\report-"+dataTimeStamp+".html");
		reporter.config().setDocumentTitle("Extent Reports");
		reporter.config().setReportName("Vtiger Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		//Generate empty report
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http://localhost:8888/");
		reports.setSystemInfo("Base Platform", "Windows");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Test Engineer", "Brindha");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On Finish executed");
		
		//Flushing the report
		reports.flush();
	}
	
}
