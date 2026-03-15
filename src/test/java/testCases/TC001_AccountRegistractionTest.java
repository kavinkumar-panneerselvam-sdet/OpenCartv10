package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistractionTest extends BaseClass{

	@Test (groups= {"Regression","Master"})
	public void AccntRegistrationTest()
	{
		try {
		
		logger.info("*****Test Started*****");
		
		HomePage hp=new HomePage(driver);
		
		logger.info("Clicked on My Account Link");
		hp.ClickMyAccount();
		
		logger.info("Clicked on Register Link");
		hp.ClickRegister();
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumber());
		
		String psswd=randomAlphaNumberic();
		
		
		regpage.setPassword(psswd);
		regpage.setConfirmPassword(psswd);
		
		regpage.ClickPolicy();
	    regpage.ClickContinue();
		
		String confrmmsg=regpage.getConfirmation();
		Assert.assertEquals(confrmmsg, "Your Account Has Been Created!");
		if (confrmmsg.equals("Your Account Has Been Created!"))
		{
		Assert.assertTrue(true);
		}
		else 
		{
			logger.error("Test Failed");
			logger.debug("Debug mode logs");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e) 
		{
			Assert.fail();
		}
		
		logger.info("Test completed");
	}


	
	
  
	
	
	
	
	
	
	
	
}
