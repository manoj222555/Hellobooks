package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;


public class TC003_LoginDDT extends  BaseClass{

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="Datadriven") // getting data provider from different class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("********Starting TC_003_LoginTest**********");
		
		try
		{
		//Home Page
		 HomePage hp=new HomePage(driver);
		 hp.clickMyAccount();
		 hp.clickLogin();
		 
		 //Login Page
		 LoginPage lp=new LoginPage(driver);
		 lp.setEmail(email);
		 lp.setPassword(pwd);
		 lp.clickLogin();
		 
		 //My Account Page
		 MyAccountPage macc=new MyAccountPage(driver);
		 boolean targetPage=macc.isMyAccountPageExists();
		 
		 exp = exp.trim().toLowerCase();
		 
		 //Validation
		 
		 /* Data is valid - Login success - test pass - logout
		  Data is valid -- login failed - test fail
		  
		  Data is invalid - login success - test fail - logout
		  Data is invalid - login failed -- test pass
		  */
		 
		 if(exp.equalsIgnoreCase("valid"))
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
		 
		 if(exp.equalsIgnoreCase("invalid"))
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
			Assert.fail();
		}
		 logger.info("********Finished TC_003_LoginTest**********");
	}

}
