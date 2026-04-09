package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjectClass.HomePage;
import pageObjectClass.LoginPage;
import testBase.BaseClass;

public class TC02_AccLogin extends BaseClass {
	
	@Test
	public void verify_LoginFunctionality()
	{
		logger.info("****TC02_AccLogin started*****");
		
		try
		{
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(properties.getProperty("lgEmail"));
		lp.enterPassword(properties.getProperty("lgPassword"));
		lp.clickOnLogin();
		
		String accTitle = driver.getTitle();
		System.out.println(accTitle);
		Assert.assertEquals(accTitle,"Insurance Broker System");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		HomePage hp = new HomePage(driver);
		hp.clickOnLogOut();
		
		logger.info("****TC02_AccLogin finished****");
	}

}
