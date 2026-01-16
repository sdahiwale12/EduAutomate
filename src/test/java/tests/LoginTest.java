package tests;

import Basetest.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LogInPage;

import java.io.IOException;

import static Basetest.BaseTest.report;

public class LoginTest extends BaseTest {

        private LogInPage loginpage;
        private DashboardPage dashboard;

        @BeforeClass
        public void setup(){
            driverSetup();
            loginpage = new LogInPage(driver);
            dashboard = new DashboardPage(driver);
        }

        @Test
        public void logincheck() throws IOException {
            ExtentTest test = report.createTest("Coursera User Login Test");
            test.info("Starting login test");
            openUrl();
            test.pass("Navigated to coursera!");
            loginpage.clickLoginButton();
            test.pass("Login Button Clicked");
            loginpage.enterEmailId();
            test.info("Email Address entered");
            loginpage.enterPassword();
            test.info("Password Entered and Finish button clicked...");
            test.pass("User logged in successfully");
            String name = dashboard.verifyUserName();
            Assert.assertEquals(name, "Sahil");
            test.pass("User Verified");
            dashboard.logout();
            test.pass("Logged out successfully");
            closeBrowser();
        }


}
