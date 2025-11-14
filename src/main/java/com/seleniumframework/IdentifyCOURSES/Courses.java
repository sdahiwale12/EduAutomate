package com.seleniumframework.IdentifyCOURSES;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.aventstack.extentreports.Status;
//import com.seleniumframework.*;

public class Courses extends BaseClass {
	By search = By
			.xpath("//*[@id='rendered-content']/div/header/div/div/div/div[1]/div[3]/div/form/div/div/div[1]/div[1]/input");
	By button = By
			.xpath("//*[@id='rendered-content']/div/header/div/div/div/div[1]/div[3]/div/form/div/div/div[1]/button[2]/div");
	By level = By.xpath("//div[text()='Level']");
	By Beginner = By
			.xpath("/html/body/div[3]/div/div/main/div/div/div/div/div/div/div/div/div[1]/div/div/div[3]/fieldset/div/div[1]/div/div/label/span[1]/span/input");
	By language = By
			.xpath("//*[@id=\"main\"]/div/div/div/div/div/div/div/div/div[1]/div/div/div[7]/div/button");
	By english = By
			.xpath("/html/body/div[10]/div[3]/div/div/div[2]/div[2]/div/div[5]/div/label/span[1]/span/input");
	By apply = By
			.xpath("//div[@class='cds-Dialog-dialog']/div[2]/div[3]/button/span");
	By courses = By
			.xpath("/html/body/div[3]/div/div/main/div/div/div/div/div/div/div/div/div[1]/div/div/div[5]/fieldset/div/div[1]/div/div/label/span[1]/span/input");

	By name = By
			.xpath("//*[@id=\"main\"]/div/div/div/div/div/div/div/div/div[2]/div[2]/div/div/ul/li/div/div/a/div/div[2]/div[1]/h2");
	By rating = By
			.xpath("//*[@id=\"main\"]/div/div/div/div/div/div/div/div/div[2]/div[2]/div/div/ul/li/div/div/a/div/div[2]/div[2]/div/p[1]");

	public void find() throws InterruptedException, IOException {
		exttest = report
				.createTest("Display two courses for beginner Web Development. ");
		wait(30, search);
		driver.findElement(search).sendKeys("Web Development");
		driver.findElement(button).click();
		// wait(30, level);
		Thread.sleep(3000);

		driver.findElement(Beginner).click();
		exttest.log(Status.PASS, "Beginners selected Successfully");
		Thread.sleep(3000);
		driver.findElement(language).click();

		driver.findElement(english).click();
		driver.findElement(apply).click();
		exttest.log(Status.PASS, "English selected Successfully");
		// wait(30, name);
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(courses)).click().build()
				.perform();
		exttest.log(Status.PASS, "Courses selected Successfully");

		System.out.println("The courses and their ratings are: ");
		List<WebElement> names = driver.findElements(name);
		List<WebElement> ratings = driver.findElements(rating);

		exttest.log(Status.INFO,
				"Courses and Ratings are going to be displayed");

		String parentPage = driver.getWindowHandle();
		for (int i = 0; i < 2; i++) {
			wait.until(ExpectedConditions.visibilityOf(names.get(i)));
			System.out.println(names.get(i).getText());
			System.out.println(ratings.get(i).getText());
			act.moveToElement(names.get(i)).click().build().perform();
			gettingDuration(parentPage);
		}
		exttest.log(Status.PASS, "Courses are displayed Successfully");
		Thread.sleep(3000);
	}

	public void gettingDuration(String parentPage) {
		List<String> list2 = new ArrayList<String>(driver.getWindowHandles());
        for (String s : list2) {
            if (!s.equals(parentPage)) {
                driver.switchTo().window(s);
                WebElement durationEle = driver
                        .findElement(By
                                .xpath("//*[@id='main']/div/div[2]/div/div/div/div[2]/div/div/div[5]/div[2]//span"));
                String duration = durationEle.getText();
                System.out.println(duration);
                driver.close();
                driver.switchTo().window(parentPage);
            }
        }
	}
}
