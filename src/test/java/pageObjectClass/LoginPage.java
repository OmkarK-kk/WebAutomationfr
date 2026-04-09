package pageObjectClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[contains(text(),'Register')]")
	WebElement btnRegister;
	
	@FindBy(xpath="//input[@id='email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@name='submit']")
	WebElement btnLogin;
	
	//Action methods
	public void clickOnRegister()
	{
		btnRegister.click();
	}
	
	public void enterEmail(String email)
	{
		txtEmail.clear();
		txtEmail.sendKeys(email);
	}
	
	public void enterPassword(String psd)
	{
		txtPassword.clear();
		txtPassword.sendKeys(psd);
	}
	
	public void clickOnLogin()
	{
		btnLogin.click();
	}

}
