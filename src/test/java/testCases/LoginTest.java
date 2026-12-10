package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Homepage;
import pageObject.Login;
import pageObject.MyAccount;
import testBaseClass.BaseClass;

public class LoginTest extends BaseClass
{
	@Test(groups= {"Sanity","Master"}) //Step8 groups added
	public void test_Login()
	{
		logger.info("Starting TC_002_LoginTest");
		
		try
		{				
			Homepage hp=new Homepage(driver);
			
			hp.clickMyAccount();
						
			hp.clickLogin();
			
			Login lp=new Login(driver);
			
			lp.Emailid(rb.getString("email")); // valid email, get it from properties file
			
			lp.Password(rb.getString("password")); // valid password, get it from properties file
			
			lp.Loginemail();
			
			MyAccount macc=new MyAccount(driver);
			
			boolean targetpage=macc.isMyAccountExist();
						
			Assert.assertEquals(targetpage, true);
			
		}	
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info(" Finished TC_002_LoginTest");
		
	}
	
	
}