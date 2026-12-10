package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.RegisterPage;
import pageObject.Homepage;
import testBaseClass.BaseClass;

public class Registearation_page extends BaseClass
{
	@Test(groups= {"Regression","Master"}) //Step8 groups added
	public void test_account_Registration() throws InterruptedException
	{		
		logger.info("Strating TC_001_AccountRegistrationtTest");
		try {
			Homepage hp = new Homepage(driver);
			hp.clickMyAccount();
			logger.info("Clicked on My Account ");
			
			hp.clickRegister();
			logger.info("Clicked on Register ");

			RegisterPage regpage = new RegisterPage(driver);
			
			regpage.initialname(randomeString().toUpperCase());
			logger.info("Provided First Name ");

			regpage.Lastname(randomeString().toUpperCase());
			logger.info("Provided Last Name ");

			regpage.Emailid(randomeString() + "@gmail.com");// randomly generated the email
			//regpage.setEmail("pavannoltraining@gmail.com");// duplicate email should fail test case
			logger.info("Provided Email ");

			regpage.Tlephone(randomeNumber());
			logger.info("Provided Telephone ");

			regpage.Pass("test@123");
			logger.info("Provided Password ");

			regpage.Cpassword("test@123");
			logger.info("Provided Confrmed Password ");

			regpage.Agreeg1();
			logger.info("Set Privacy Policy ");

			regpage.Conti();
			logger.info("Clicked on Continue ");

			Thread.sleep(2000);

			String confmsg = regpage.getConfirmMasg();
			Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			Assert.fail();
		}

		logger.info("Finished TC_001_AccountRegistrationtTest");
	}
					
}