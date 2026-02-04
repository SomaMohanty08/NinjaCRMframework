package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText= "Campaigns")
	private WebElement CAMPAIGNLINK;
	
	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement CREATECAMPAIGN;

	@FindBy(xpath="//a[text()='Products']")
	private WebElement PRODUCTLINK;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement TOASTMSG;

	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement ICON;

	@FindBy(xpath="//div[text()='Logout ']")
	private WebElement LOGOUT;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement CLOSETOASTMSG;
	
	
	public WebElement getCAMPAIGNLINK() {
		return CAMPAIGNLINK;
	}

	public WebElement getCLOSETOASTMSG() {
		return CLOSETOASTMSG;
	}

	public WebElement getCREATECAMPAIGN() {
		return CREATECAMPAIGN;
	}

	public WebElement getPRODUCTLINK() {
		return PRODUCTLINK;
	}
	
	public WebElement getTOASTMSG() {
		return TOASTMSG;
	}
	
	public WebElement getICON() {
		return ICON;
	}
	
	public WebElement getLOGOUT() {
		return LOGOUT;
	}

}
