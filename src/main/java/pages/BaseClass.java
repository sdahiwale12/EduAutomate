package pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import utilities.Resourceloader;

public class BaseClass {
	public static WebDriver driver;
	public static Actions act;
	public static Properties prop;
	public static WebDriverWait wait;
	public static ExtentSparkReporter exthtml;
	public static ExtentTest exttest;
	public static ExtentReports report;
    //String PropFilePath = "C:\\Users\\sdahi\\OneDrive\\Documents\\Downloads\\IdentiryCourses\\src\\main\\resources\\config.properties";

	@SuppressWarnings("deprecation")
	public void driverSetup() {
		prop = new Properties();
		try {
			prop.load(Files.newInputStream(Paths.get(System.getProperty("user.dir") + "\\src\\main\\resources\\config.properties")));
//            Resourceloader loader = new Resourceloader();
//            InputStream stream = loader.getresource(PropFilePath);
//            prop.load(stream);

            if (prop.getProperty("browserName").equals("chrome")) {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(); // Initializing the new chrome driver
            }
            else if (prop.getProperty("browserName").equals("firefox")) {
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver(); // Initializing the new firefox driver
            }

            driver.manage().window().maximize(); // To maximize the window
            act = new Actions(driver);
            //driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10)); // Waiting time to page the load completely
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Adding driver waits to timeouts
            exthtml = new ExtentSparkReporter(System.getProperty("user.dir")
                    + "/ExtentReport/output.html");

            report = new ExtentReports();
            report.attachReporter(exthtml);

		} catch (Exception e) {
			e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties", e);
		}
	}

	public void openUrl() // Method to open URL for smoke test
	{
		driver.get(prop.getProperty("Baseurl"));
        //Wait for page to be ready instead of fixed timeout
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(driver -> ((JavascriptExecutor)driver).executeScript("return document.readyState").equals("complete"));

        // Verify Coursera loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='cds-9 css-0 cds-11 cds-grid-item']//div[@class='css-guxf6x']//div//*[name()='svg']")));
	}

	// Function to Put Wait
	@SuppressWarnings("deprecation")
	public void wait(int sec, By locator) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void closeBrowser() throws IOException // method to close the browser
	{
		report.flush();
		driver.quit(); // To close the browser
	}
}
