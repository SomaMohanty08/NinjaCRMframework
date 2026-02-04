package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	WebDriver driver;

	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement ADDPRODUCTBUTTON;
	
	@FindBy(name="productName")
	private WebElement PRODUCTNAME;
	
	@FindBy(name="quantity")
	private WebElement QUANTITY;
	
	@FindBy(name="price")
	private WebElement PRICE;

	@FindBy(name="productCategory")
	private WebElement PRODUCTCATEGORY;
	
	@FindBy(name="vendorId")
	private WebElement VENDORID;

	@FindBy(xpath="//button[text()='Add']")
	private WebElement ADDPRODUCT;
	
	public WebElement getADDPRODUCTBUTTON() {
		return ADDPRODUCTBUTTON;
	}

	public WebElement getPRODUCTNAME() {
		return PRODUCTNAME;
	}

	public WebElement getQUANTITY() {
		return QUANTITY;
	}

	public WebElement getPRICE() {
		return PRICE;
	}

	public WebElement getPRODUCTCATEGORY() {
		return PRODUCTCATEGORY;
	}

	public WebElement getVENDORID() {
		return VENDORID;
	}

	public WebElement getADDPRODUCT() {
		return ADDPRODUCT;
	}

	
	
}
