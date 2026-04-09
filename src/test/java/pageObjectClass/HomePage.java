package pageObjectClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@class='btn btn-danger']")
	WebElement btnLogout;
	
	@FindBy(xpath="//a[contains(text(),'Request Quotation')]")
	WebElement lnkQuotation;
	
	@FindBy(xpath="//a[contains(text(),'Retrieve Quotation')]")
	WebElement lnkRetrieveQuote;
	
	@FindBy(xpath="//a[starts-with(text(),'Profile')]")
	WebElement lnkProfile;
	
	@FindBy(xpath="//a[@id='ui-id-5']")
	WebElement lnkEditProfile;
	
	public void clickOnLogOut()
	{
		btnLogout.click();
	}
	
	public void clickOnQuotation()
	{
		lnkQuotation.click();
	}
	
	public void clickOnRetQuotation()
	{
		lnkRetrieveQuote.click();
	}
	
	public void clickOnProfile()
	{
		lnkProfile.click();
	}
	
	public void clickOnEditProfile()
	{
		lnkEditProfile.click();
	}
}
