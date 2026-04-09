package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectClass.BasePage;
import pageObjectClass.HomePage;
import pageObjectClass.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC03_LoginDDT extends BaseClass {
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void verify_LoginDDT(String email, String pwd, String exp)
	{
		logger.info("***** TC03_LoginDDT satrted *****");
		
		try
		{
		LoginPage lp = new LoginPage(driver);
		HomePage hp = new HomePage(driver);
		
		lp.enterEmail(email);
		lp.enterPassword(pwd);
		lp.clickOnLogin();
		String lgTitle = driver.getTitle();
		Assert.assertEquals(lgTitle, "Insurance Broker System");
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(lgTitle.equals("Insurance Broker System"))
			{
				hp.clickOnLogOut();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
			
		}
		
		if(exp.equalsIgnoreCase("invalid"))
		{
			if(lgTitle.equals("Insurance Broker System"))
			{
				hp.clickOnLogOut();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
			
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("***** TC03_LoginDDT Executed *****");
	
	}
}
