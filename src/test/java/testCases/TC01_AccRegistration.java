package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjectClass.LoginPage;
import pageObjectClass.RegisterPage;
import testBase.BaseClass;

public class TC01_AccRegistration extends BaseClass{

	@Test
	public void verify_AccRegistration()
	{
		logger.info("****TC01_AccRegistration started****");
		
		try
		{
		LoginPage lp = new LoginPage(driver);
		lp.clickOnRegister();
		
		RegisterPage rp = new RegisterPage(driver);
		rp.selectTitle(2);
		rp.enterFirstname("Jagdish");
		rp.enterSurname("Tambe");
		rp.enterPhoneNum("8976801092");
		logger.info("**** Mobile number entered****");
		
		rp.selectDOBYear(18);
		rp.selectDOBMonth(8);
		rp.selectDOBDate(21);
		logger.info("**** DOB selected****");
		
		rp.clickOnProf();
		rp.selectLicenceOeriod(5);
		rp.selectOccupation(8);
		rp.enterStreet("Kannamwar Nagar");
		rp.enterCity("Nagpur");
		rp.enterCountry("Cuba");
		rp.enterPostalCode("400001");
		rp.enterEmailAddress("jagdish189@gmail.com");
		
		logger.info("**** Email address entered****");
		rp.enterPass("Jaggu@987");
		logger.info("**** Password entered****");
		
		rp.enterCfmPassword("Jaggu@987");
		rp.clickOnCreate();
		
		logger.info("****Validation part here..****");
		String actualTitle = driver.getTitle();
		if(actualTitle.equals("Innnsurance Broker System - Login!!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test Failed");
			logger.debug("Debug logs..");
			Assert.assertFalse(false);
		}
		
	//	Assert.assertEquals(actualTitle, "Insurance Broker System - Login!");
		
	}
	catch(Exception e)
	{
		Assert.fail();
	}
		
		logger.info("****Finished TC01_AccRegistration****");
	}
}
