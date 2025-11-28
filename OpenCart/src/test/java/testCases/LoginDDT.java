package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.Base_Class;
import utilities.DataProviders;


public class LoginDDT extends Base_Class {

		@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)

		public void verify_loginDDT(String email, String password, String exp)
		{
			logger.info("**** Starting TC_003_LoginDDT *****");
			try {
			//Home page
				HomePage hp=new HomePage(driver);
				hp.clickMyAccount();
				hp.clickLogin(); //Login link under MyAccount
				//Login page
				LoginPage lp=new LoginPage(driver);

				lp.setemail(email);

				lp.setpwd(password);

				lp.clicklogin(); //Login button
				
				//My Account Page
				MyAccount macc=new MyAccount(driver);
				boolean targetPage=macc.isMyAccountPageExists();
				if(exp.equalsIgnoreCase("Valid"))
				{
					if(targetPage==true)
					{
						macc.clickLogout();
						Assert.assertTrue(true);
					}
					else
					{
						Assert.assertTrue(false);
					}
				}
				if(exp.equalsIgnoreCase("Invalid"))
				{
					if(targetPage==true)
					{
						macc.clickLogout();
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
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			logger.info("**** Finished TC_003_LoginDDT *****");
		}
	
/*	public void verify_data() throws InterruptedException
	{
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin(); //Login link under MyAccount
		
		
		LoginPage LP= new LoginPage(driver);
		LP.setemail("login1207@gmail.com");
		LP.setpwd("test@123");
		LP.clicklogin();
		
		MyAccount my_acc=new MyAccount(driver);

		boolean tp=my_acc.isMyAccountPageExists();

		Assert.assertEquals(tp, true,"Login Passed");
		}
		catch(Exception e)
		{
		Assert.fail();
		
		Thread.sleep(5000);
		MyAccount myacc=new MyAccount(driver);
		myacc.clickLogout();
		
		}*/
		
	}
	
