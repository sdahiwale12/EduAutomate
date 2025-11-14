package com.seleniumframework.IdentifyCOURSES;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.Select;
import com.aventstack.extentreports.Status;
//import com.seleniumframework.*;

public class ErrorCapture extends BaseClass{
	By opt = By.xpath("//a[text()='For Enterprise']");
	By campus = By.xpath("/html/body/div[3]/div[1]/div[2]/ul[1]/li[12]/a");
	By fname = By.id("FirstName");
	By lname = By.id("LastName");
	
	By func = By.id("C4C_Job_Title__c");
	By title = By.id("Title");
	By email = By.id("Email");
	By phone = By.id("Phone");
	By comp = By.id("Company");
	By type = By.id("Institution_Type__c");
	By disc = By.id("Primary_Discipline__c");
	By country = By.id("Country");
	By submit = By.xpath("//button[text()='Submit']");

	public void error() throws InterruptedException, IOException {
		exttest = report.createTest("Display error during invalid Email Address. ");
		wait(30, opt);
		driver.findElement(opt).click();
		wait(30, campus);
		driver.findElement(campus).click();
		exttest.log(Status.PASS, "Moved to For Campus Successfully");
		driver.findElement(fname).sendKeys(Read.readExcel(1, 0));
		driver.findElement(lname).sendKeys(Read.readExcel(1, 1));
		//Select s1 = new Select(driver.findElement(func));
		//s1.selectByVisibleText("Chancellor");
		driver.findElement(title).sendKeys(Read.readExcel(1, 2));
		driver.findElement(email).sendKeys(Read.readExcel(1, 3));
		driver.findElement(phone).sendKeys(Read.readExcel(1, 4));
		driver.findElement(comp).sendKeys(Read.readExcel(1, 5));
		Select s2 = new Select(driver.findElement(type));
		s2.selectByVisibleText(Read.readExcel(1, 6));
		Select s3 = new Select(driver.findElement(disc));
		s3.selectByVisibleText(Read.readExcel(1, 7));
		Select s4 = new Select(driver.findElement(country));
		s4.selectByVisibleText(Read.readExcel(1, 8));
		driver.findElement(submit).click();
		Thread.sleep(2000);
		exttest.log(Status.PASS, "Data entered and submitted Successfully");
		
		// Taking screenshot for error
		File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try
		{
		FileUtils.copyFile(scrFile, new File(System.getProperty("user.dir")+"\\Screenshot\\error1.png"));
		}
		catch(IOException e)
		{
		e.printStackTrace();
		}
		exttest.log(Status.PASS, "Screenshot taken Successfully");
		
		System.out.println("Automation Completed Successfully");
		Thread.sleep(3000);
	}
}
