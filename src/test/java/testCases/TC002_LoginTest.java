
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
//import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

    @Test(groups = {"Sanity","Master"})
    public void verify_login() {
        logger.info("******* Starting TC_002_LoginTest ********");

        try {
            // Login Page
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(p.getProperty("email"));
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();

        } catch (Exception e) {
            logger.error("Exception during login test: " + e.getMessage());
            Assert.fail("Test failed due to exception");
        }

        logger.info("******* Finished TC_002_LoginTest ********");
    }
}

