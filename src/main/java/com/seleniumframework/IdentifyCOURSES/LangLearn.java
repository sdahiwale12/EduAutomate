package com.seleniumframework.IdentifyCOURSES;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.Status;
//import com.seleniumframework.*;

public class LangLearn extends BaseClass{
	By search = By.xpath("//*[@id=\"rendered-content\"]/div/header/div/div/div/div[1]/div[3]/div/form/div/div/div[1]/div[1]/input");
	By button = By.xpath("//*[@id=\"rendered-content\"]/div/header/div/div/div/div[1]/div[3]/div/form/div/div/div[1]/button[2]/div");
	By lang = By.xpath("//div[text()='Language']");
	By show = By.xpath("//*[@id='main']/div/div/div/div/div/div/div/div/div[1]/div/div/div[7]/div/button");
	By langs = By.xpath("//div[@id='checkbox-group']/div/div/label/span[2]");
	By close = By.xpath("//div[@class='cds-Dialog-dialog']/div[2]/div[3]/button/span");
	
	By label = By.xpath("//div[@class='rc-SearchFiltersContainer']/div/div[3]/fieldset/div/div");
	By level = By.xpath("//div[text()='Level']");

	public void learningLang() throws InterruptedException, IOException {
		exttest = report.createTest("Extract all languages and levels with counts for Learning Language. ");
		wait(30, search);
		driver.findElement(search).sendKeys("Learning Language");
		driver.findElement(button).click();
		Thread.sleep(2000);
		driver.findElement(show).click();
		//System.out.println("The languages are: ");
		Thread.sleep(2000);
		List<WebElement> langsall = driver.findElements(langs);
		System.out.println("Total Count Of Languages : " + langsall.size());
		System.out.println("The languages are: ");
		for (int j = 0; j < langsall.size(); ++j) {
			System.out.println(langsall.get(j).getText());
		}
		driver.findElement(close).click();
		//wait(30, level);
		Thread.sleep(3000);
		//driver.findElement(level).click();
		exttest.log(Status.PASS, "All Languages are extracted Successfully");
		//System.out.println("The levels are: ");
		List<WebElement> labels = driver.findElements(label);
		System.out.println("Total Count Of Levels : " + labels.size());
		System.out.println("The levels are: ");
		for (int j = 0; j < labels.size(); ++j) {
			System.out.println(labels.get(j).getText());
		}
		exttest.log(Status.PASS, "All levels are extracted Successfully");
		Thread.sleep(3000);
	}
}
