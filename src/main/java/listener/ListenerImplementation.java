package listener;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener   {

	public ExtentReports report;
	public ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		
		Date d= new Date();
		String newdate=d.toString().replace(" ","_").replace(":","_");
		ExtentSparkReporter spark= new ExtentSparkReporter("./NinjaCRMReport/reports_"+newdate+".html");
		spark.config().setDocumentTitle("NinzaCRMReports");
		spark.config().setReportName("CRM Reports");
		spark.config().setTheme(Theme.DARK);
		
		report= new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Window 11");
		report.setSystemInfo("Browser", "chrome");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}


	@Override
	public void onTestStart(ITestResult result) {
		//Reporter.log("execution started",true);
				test=report.createTest(result.getMethod().getMethodName());
				test.log(Status.INFO,"====="+result.getMethod().getMethodName()+ "Execution started");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//Reporter.log("execution done successfully",true);
				test.log(Status.PASS,"====="+result.getMethod().getMethodName()+ "Execution successfully done ");
			}

	

	@Override
	public void onTestFailure(ITestResult result) {
		String testname= result.getMethod().getMethodName();
		Date d= new Date();
	    String newdate=d.toString().replace(" ","_").replace(":","_");
	   /*System.out.println(newdate);
	    TakesScreenshot ts= (TakesScreenshot)BaseClass.sdriver;
	    File temp = ts.getScreenshotAs(OutputType.FILE);
	    File perm= new File("./screenshot/Ninza_"+newdate+".png");
		try {
			FileHandler.copy(temp, perm);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} */
	    
	    TakesScreenshot ts= (TakesScreenshot)BaseClass.sdriver;
	    String temp=ts.getScreenshotAs(OutputType.BASE64);
	    test.addScreenCaptureFromBase64String(temp,testname+newdate);
	    test.log(Status.FAIL,"====="+result.getMethod().getMethodName()+ "Execution Failed ");
	    

		

	}

	@Override
	public void onTestSkipped(ITestResult result) {
	//Reporter.log("execution skipped",true);
		
		test.log(Status.SKIP,"====="+result.getMethod().getMethodName()+ "Execution Skipped ");
	}
}
	
	
	

