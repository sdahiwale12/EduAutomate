import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.DashboardPage;
import pages.LogInPage;

import java.io.IOException;

public class LoginTest extends BaseClass {

        private LogInPage loginpage = new LogInPage();
        private DashboardPage dashboard = new DashboardPage();

        @BeforeClass
        public void setup(){
            driverSetup();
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
