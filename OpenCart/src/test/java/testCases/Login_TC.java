package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.Base_Class;

public class Login_TC extends Base_Class
{
@Test
public void verify_login()
{
logger.info("**** Starting TC_002_LoginTest  ****");
logger.debug("capturing application debug logs....");
try
{
//Home page
HomePage hp=new HomePage(driver);
hp.clickMyAccount();
logger.info("clicked on myaccount link on the home page..");
hp.clickLogin(); //Login link under MyAccount
logger.info("clicked on login link under myaccount..");

//Login page
LoginPage lp=new LoginPage(driver);
logger.info("Entering valid email and password..");
lp.setemail(p.getProperty("email"));
lp.setpwd(p.getProperty("password"));
lp.clicklogin(); //Login button
logger.info("clicked on ligin button..");

//My Account Page
MyAccount macc=new MyAccount(driver);

boolean targetPage=macc.isMyAccountPageExists();

Assert.assertEquals(targetPage, true,"Login failed");
}
catch(Exception e)
{
Assert.fail();
}

logger.info("**** Finished TC_002_LoginTest  ****");
}
}
