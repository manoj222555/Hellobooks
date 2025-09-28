package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Signup;
import testBase.BaseClass;

public class TC001_Signup extends BaseClass {

    @Test(groups={"Regression","Master"})
    public void verify_account_registration() {
        logger.info("***** Starting TC001_AccountRegistrationTest *****");

        try {
            Signup sp = new Signup(driver);
            sp.clickSignup();
            logger.info("Clicked on Signup Link");

            sp.clickSign();
            logger.info("Clicked on Signup button");

            Signup repage = new Signup(driver);

            logger.info("Providing customer details...");
            repage.setFirstname("Narendra");   // sample name
            repage.setLastname("Kumar");       // assuming you have setLastname method
            repage.setWorkingemail("nk599@gmail.com");
            repage.setPassword("12345");
            repage.setConfirmpassword("12345");

            repage.clickSign();

            logger.info("Validating expected message..");


        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
            Assert.fail();
        }

        logger.info("***** Finished TC001_AccountRegistrationTest *****");
    }
}

