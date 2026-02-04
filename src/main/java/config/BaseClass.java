package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebdriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {
	
	public WebDriver driver = null;
	public static WebDriver sdriver= null;
	public PropertyUtility plib= new PropertyUtility();
	public ExcelUtility elib= new ExcelUtility(); 
	public WebdriverUtility wlib= new WebdriverUtility();
	public JavaUtility jlib= new JavaUtility();
	
	@BeforeSuite
	public void beforesuite(){
		Reporter.log("estrablish of database connectivity",true);
	}
	
	@AfterSuite
	public void aftersuite(){
		Reporter.log("Closing of database connectivity",true);
	}
	
	@BeforeTest
	public void beforetest(){
		Reporter.log("used for parallel test",true);
	}
	
	@AfterTest
	public void aftertest(){
		Reporter.log("used for parallel test",true);
	}
	@BeforeClass
	public void beforeclass() throws IOException{
	   
	    String BROWSER = plib.toReadDataFromPropertyFile("browser");
		if(BROWSER.equals("chrome"))
		{ ChromeOptions settings = new ChromeOptions(); 
		  Map<String, Object> prefs = new HashMap<>(); 
		  prefs.put("profile.password_manager_leak_detection", false); 
		  settings.setExperimentalOption("prefs", prefs);
		  driver= new ChromeDriver(settings);
		}
		else if(BROWSER.equals("edge"))
		{driver= new EdgeDriver();
		}
		
		sdriver=driver;
		wlib.toMaximise(driver);
		wlib.waitForPagetoLoad(driver);
		
	}
	
	@AfterClass
	public void afterclass(){
		driver.close();
	}
	@BeforeMethod
	public void beforemethod() throws IOException{
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		driver.get(URL);
		//login
		LoginPage lp= new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBTN().click();
	}
	
	@AfterMethod
	public void aftermethod() {
		
		HomePage hp= new HomePage(driver);
		WebElement icon=hp.getICON();
		wlib.mouseOverAction(driver, icon);
		hp.getLOGOUT().click();
		
	}

	
	
	
	

}
