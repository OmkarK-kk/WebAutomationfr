package pageObjectClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage extends BasePage {
	
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//select[@id='user_title']")
	WebElement drpTitle;
	
	@FindBy(xpath="//input[@id='user_firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath="//input[@id='user_surname']")
	WebElement txtSurname;
	
	@FindBy(xpath="//input[@id='user_phone']")
	WebElement txtPhone;
	
	@FindBy(xpath="//select[@id='user_dateofbirth_1i']")
	WebElement drpDOBYear;
	
	@FindBy(xpath="//select[@id='user_dateofbirth_2i']")
	WebElement drpDOBMonth;
	
	@FindBy(xpath="//select[@id='user_dateofbirth_3i']")
	WebElement drpDOBDate;
	
	@FindBy(xpath="//input[@id='licencetype_t']")
	WebElement radioFull;
	
	@FindBy(xpath="//input[@id='licencetype_f']")
	WebElement radioProf;
	
	@FindBy(xpath="//select[@id='user_licenceperiod']")
	WebElement drpLicPeriod;
	
	@FindBy(xpath="//select[@id='user_occupation_id']")
	WebElement drpOccupation;
	
	@FindBy(xpath="//input[@id='user_address_attributes_street']")
	WebElement txtStreet;
	
	@FindBy(xpath="//input[@name='city']")
	WebElement txtCity;
	
	@FindBy(xpath="//input[@name='county']")
	WebElement txtCountry;
	
	@FindBy(xpath="//input[@name='post_code']")
	WebElement txtPostalCode;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtEmailAdd;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtPass;
	
	@FindBy(xpath="//input[@name='c_password']")
	WebElement cfmPassword;
	
	@FindBy(xpath="//input[@name='submit']")
	WebElement btnCreate;
	
	@FindBy(xpath="//input[@id='resetform']")
	WebElement btnReset;
	
	public void selectTitle(int title)
	{
		Select drp1 = new Select(drpTitle);
		drp1.selectByIndex(title);
	}
	
	public void enterFirstname(String fname)
	{
		txtFirstname.clear();
		txtFirstname.sendKeys(fname);
	}
	
	public void enterSurname(String lname)
	{
		txtSurname.clear();
		txtSurname.sendKeys(lname);
	}
	
	public void enterPhoneNum(String ph)
	{
		txtPhone.clear();
		txtPhone.sendKeys(ph);
	}
	
	public void selectDOBYear(int year)
	{
		Select drpYear = new Select(drpDOBYear);
		drpYear.selectByIndex(year);
	}
	
	public void selectDOBMonth(int month)
	{
		Select drpMonth = new Select(drpDOBMonth);
		drpMonth.selectByIndex(month);
	}
	
	public void selectDOBDate(int date)
	{
		Select drpDate = new Select(drpDOBDate);
		drpDate.selectByIndex(date);
	}
	
	public void clickOnFull()
	{
		radioFull.click();
	}
	
	public void clickOnProf()
	{
		radioProf.click();
	}
	
	public void selectLicenceOeriod(int period)
	{
		Select LicPeriod = new Select(drpLicPeriod);
		LicPeriod.selectByIndex(period);
	}
	
	public void selectOccupation(int occ)
	{
		Select Occupation = new Select(drpOccupation);
		Occupation.selectByIndex(occ);
	}
	
	public void enterStreet(String street)
	{
		txtStreet.clear();
		txtStreet.sendKeys(street);
	}
	
	public void enterCity(String city)
	{
		txtCity.clear();
		txtCity.sendKeys(city);
	}
	
	public void enterCountry(String country)
	{
		txtCountry.clear();
		txtCountry.sendKeys(country);
	}
	
	public void enterPostalCode(String pCode)
	{
		txtPostalCode.clear();
		txtPostalCode.sendKeys(pCode);
	}
	
	public void enterEmailAddress(String email)
	{
		txtEmailAdd.clear();
		txtEmailAdd.sendKeys(email);
	}
	
	public void enterPass(String pass)
	{
		txtPass.clear();
		txtPass.sendKeys(pass);
	}
	
	public void enterCfmPassword(String cPass)
	{
		cfmPassword.clear();
		cfmPassword.sendKeys(cPass);
	}
	
	public void clickOnCreate()
	{
		btnCreate.click();
	}
	
	
}
