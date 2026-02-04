package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {

	WebDriver driver;

	public CreateCampaignPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@name='campaignName']")
	private WebElement CAMPAIGNNAME;
	
	@FindBy(xpath="//input[@name='targetSize']")
	private WebElement TARGETSIZE;
	
	@FindBy(name="campaignStatus")
	private WebElement CAMPAIGNSTATUS;
	
	@FindBy(name="expectedCloseDate")
	private WebElement EXPECTEDDATE;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement CREATECAMPAIGN;
	
	public WebElement getCAMPAIGNNAME() {
		return CAMPAIGNNAME;
	}

	public WebElement getTARGETSIZE() {
		return TARGETSIZE;
	}

	public WebElement getCAMPAIGNSTATUS() {
		return CAMPAIGNSTATUS;
	}

	public WebElement getEXPECTEDDATE() {
		return EXPECTEDDATE;
	}

	
	public WebElement getCREATECAMPAIGN() {
		return CREATECAMPAIGN;
	}

}
