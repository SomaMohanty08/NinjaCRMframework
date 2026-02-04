package campaign;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;
/*
public class CreateCampaignTest extends BaseClass {
	
	
	
	@Test
	public void CreatecampaignwithMandatorydetailsTest() throws EncryptedDocumentException, IOException{
		
		//reading data from excel
		
		String CAMPAIGNNAME= elib.toReadDataFromExcelFile("Sheet4", 1, 1);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet4", 1, 2);

		
		//homepage
		HomePage hp= new HomePage(driver); 
		hp.getCREATECAMPAIGN().click();
		//create campaign
	    CreateCampaignPage ccp= new CreateCampaignPage(driver);
	    ccp.getCAMPAIGNNAME().sendKeys(CAMPAIGNNAME);
	    WebElement targetsize = ccp.getTARGETSIZE();
        targetsize.clear();
        targetsize .sendKeys(TARGETSIZE);
       
        ccp.getCREATECAMPAIGN().click();
        WebElement toastmsg = hp.getTOASTMSG();
        wlib.waitForVisibilityOfElement(driver, toastmsg);
        String message = toastmsg.getText();
        //System.out.println(message);
        //System.out.println(CAMPAIGNNAME);
        if(message.contains(CAMPAIGNNAME))
        {
        	System.out.println("Campaign has been created successfully");
        }
        else
        {
        	System.out.println("Campaign has not been created");
        }
        
      //  driver.close();
		
	}
	
	@Test
	public void CreatecampaignwithExpecteddatedetailsTest() throws EncryptedDocumentException, IOException{
		//reading data from excel
		String CAMPAIGNNAME= elib.toReadDataFromExcelFile("sheet4", 1, 1);
		String TARGETSIZE=elib.toReadDataFromExcelFile("sheet4", 1, 2);
		
		//homepage
		HomePage hp= new HomePage(driver);
		hp.getCREATECAMPAIGN().click();
		//create campaign
		CreateCampaignPage ccp= new CreateCampaignPage(driver);
		ccp.getCAMPAIGNNAME().sendKeys(CAMPAIGNNAME);
	    WebElement targetsize = ccp.getTARGETSIZE();
		targetsize.clear();
		targetsize .sendKeys(TARGETSIZE);
		ccp.getEXPECTEDDATE().sendKeys(jlib.getexpecteddate());

		ccp.getCREATECAMPAIGN().click();
		 WebElement toastmsg = hp.getTOASTMSG();
        wlib.waitForVisibilityOfElement(driver, toastmsg);
        String message = toastmsg.getText();
        
     
		
		
	}
	
	@Test
	public void CreatecampaignwithStatusTest() throws EncryptedDocumentException, IOException{
		//reading data from excel
		
		String CAMPAIGNNAME= elib.toReadDataFromExcelFile("sheet4", 1, 1);
		String TARGETSIZE=elib.toReadDataFromExcelFile("sheet4", 1, 2);
		String STATUS=elib.toReadDataFromExcelFile("sheet4", 1, 3);	
			//homepage
			HomePage hp= new HomePage(driver);
			hp.getCREATECAMPAIGN().click();
			//create campaign
		    CreateCampaignPage ccp= new CreateCampaignPage(driver);
		    ccp.getCAMPAIGNNAME().sendKeys(CAMPAIGNNAME);
		    WebElement targetsize = ccp.getTARGETSIZE();
	        targetsize.clear();
	        targetsize .sendKeys(TARGETSIZE);
	        ccp.getCAMPAIGNSTATUS().sendKeys(STATUS);
	        ccp.getCREATECAMPAIGN().click();
	        WebElement toastmsg = hp.getTOASTMSG();
            wlib.waitForVisibilityOfElement(driver, toastmsg);
            String message = toastmsg.getText();        
           
            
	}

}


*/