package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import testBase.Base_Class;
import pageObjects.Acc_Registration_Page;
public class Acc_Reg_TC extends Base_Class{
	
@Test
public void verify_Acc_Reg()
{
	// newly added
	logger.info("***** Starting TC001_AccountRegistrationTest  ****");
	logger.debug("This is a debug log message");
	try
	{
	//till	
		
	HomePage HP= new HomePage(driver);
	HP.clickMyAccount();
	
	//newly added
	logger.info("Clicked on MyAccount Link.. ");
	
	HP.clickRegister();
	
	//newly added
	logger.info("Clicked on Register Link.. ");
	
	Acc_Registration_Page regpage= new Acc_Registration_Page(driver);
	
	//newly added
	logger.info("Providing customer details...");
	
	
	regpage.setFirstName(randomeString().toUpperCase());
	regpage.setLastName(randomeString().toUpperCase());
	regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
	regpage.setTelephone(randomeNumber());

	String password=randomAlphaNumeric();

	regpage.setPassword(password);
	regpage.setConfirmPassword(password);

	regpage.setPrivacyPolicy();
	regpage.clickContinue();
	
	//newly added
	logger.info("Validating expected message..");

	String confmsg=regpage.getConfirmationMsg();
	Assert.assertEquals(confmsg, "Your Account Has Been not Created!!");
	
	//newly added
	logger.info("Test passed");
	}
	catch (Exception e)
	{
	logger.error("Test failed: " + e.getMessage());
	Assert.fail("Test failed: " + e.getMessage());
	}
	finally
	{
	logger.info("***** Finished TC001_AccountRegistrationTest *****");
	}
	//till
	
}
}
