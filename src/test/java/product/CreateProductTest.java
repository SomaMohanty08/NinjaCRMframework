package product;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.HomePage;
import pom.ProductPage;

@Listeners(listener.ListenerImplementation.class)
public class CreateProductTest extends BaseClass {

	@Test
	public void CreateProductwithMandatorydatedetailsTest() throws EncryptedDocumentException, IOException{
		//reading data from excel
		String PRODUCTNAME= elib.toReadDataFromExcelFile("sheet5", 1, 1);
		String QUANTITY=elib.toReadDataFromExcelFile("sheet5", 1, 2);
	    String PRICE_PER_UNIT=elib.toReadDataFromExcelFile("sheet5", 1, 3);
		String CATEGORY=elib.toReadDataFromExcelFile("sheet5", 1, 4);
		String VENDOR=elib.toReadDataFromExcelFile("sheet5", 1, 5);
		//homepage
		HomePage hp= new HomePage(driver);
	    hp.getPRODUCTLINK().click();
		//productPage
		ProductPage pp= new ProductPage(driver);
		pp.getADDPRODUCTBUTTON().click();
		pp.getPRODUCTNAME().sendKeys(PRODUCTNAME+jlib.getRandomNum());
		WebElement quantity = pp.getQUANTITY();
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		WebElement price = pp.getPRICE();
		price.clear();
		price.sendKeys(PRICE_PER_UNIT);
		
		WebElement productcatagory = pp.getPRODUCTCATEGORY();
		wlib.selectByVisibletext(CATEGORY, productcatagory);
		
		WebElement vendorId = pp.getVENDORID();
		wlib.selectByVisibletext(VENDOR, vendorId);
		pp.getADDPRODUCT().click();
	    WebElement toastmsg = hp.getTOASTMSG();
		 wlib.waitForVisibilityOfElement(driver, toastmsg);
        String message = toastmsg.getText();
        System.out.println(message);
        if(message.contains(PRODUCTNAME))
        {
        	System.out.println("product has been created successfully");
        }
        else
        {
        	System.out.println("product has not been created");
        } 
        
       
		
	}

	
	
	
}
