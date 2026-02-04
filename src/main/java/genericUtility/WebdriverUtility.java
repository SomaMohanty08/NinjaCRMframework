package genericUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {

	public void toMaximise(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	
	public void waitForPagetoLoad(WebDriver driver) {
		
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
		
		 WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	
	
	public void mouseOverAction(WebDriver driver, WebElement element) {
		
		Actions a= new Actions(driver);
        a.moveToElement(element).click().perform();
	}
	
   public void clickOnWebelement(WebDriver driver, WebElement element) {
		
		Actions a= new Actions(driver);
        a.moveToElement(element).click().perform();
	}


   public void doubleClickAction(WebDriver driver, WebElement element) {
		
		Actions a= new Actions(driver);
        a.doubleClick(element).click().perform();
   }

   public void contextClickAction(WebDriver driver, WebElement element) {
		
		Actions a= new Actions(driver);
        a.contextClick(element).click().perform();
	}
	
	
	public void selectByIndex(int index,WebElement element)
	{
		Select s= new Select(element);
		s.selectByIndex(index);
	}
	
	
	public void selectByValue(String value,WebElement element)
	{
		Select s= new Select(element);
		s.selectByValue(value);
	}
	
	
	public void selectByVisibletext(String text,WebElement element)
	{
		Select s= new Select(element);
		s.selectByVisibleText(text);
	}
	
	public void switchToFrame(int index,WebDriver driver)
	{   
		driver.switchTo().frame(index);
		
	}
	
	public void switchToFrame(String value,WebDriver driver)
	{   
		driver.switchTo().frame(value);
		
	}
	
	public void switchToFrame(WebElement element,WebDriver driver)
	{   
		driver.switchTo().frame(element);
		
	}
	
	
	public void alertAndAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
		
	}
	
	public void alertAndDismiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
		
	}
	
	
	public void alertAndSendkeys(String text,WebDriver driver)
	{
		driver.switchTo().alert().sendKeys(text);
		
	}
	
	
	public String alertAndGetText(WebDriver driver)
	{
		 String text=driver.switchTo().alert().getText();
		 return text;
		
	}
	
	
	public void switchToWindow(WebDriver driver)
	{
		 String parent=driver.getWindowHandle();
		 Set<String> child = driver.getWindowHandles();
		 child.remove(parent);
		 for (String id:child)
		 {
			 driver.switchTo().window(id);
		 }
		
	}

}
