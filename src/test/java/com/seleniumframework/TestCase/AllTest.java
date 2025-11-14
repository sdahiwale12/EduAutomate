package com.seleniumframework.TestCase;

import java.io.IOException;
import org.testng.annotations.Test;
import com.seleniumframework.IdentifyCOURSES.Courses;
import com.seleniumframework.IdentifyCOURSES.ErrorCapture;
import com.seleniumframework.IdentifyCOURSES.LangLearn;

import Demo.DemoLog;

public class AllTest {
	@Test
	public void testing() throws InterruptedException, IOException
	{
		try {
		DemoLog.sample(1);
		Courses ti= new Courses();
		LangLearn b= new LangLearn();
		ErrorCapture s= new ErrorCapture();
		b.driverSetup();
		DemoLog.sample(2);
	    b.openUrl();
	    DemoLog.sample(3);
		ti.find();
		DemoLog.sample(4);
		b.openUrl();
		DemoLog.sample(3);
		b.learningLang();
		DemoLog.sample(4);
		b.openUrl();
		DemoLog.sample(3);
		s.error();
		DemoLog.sample(5);
		b.closeBrowser();
		DemoLog.sample(6);
		}
		catch(Exception e)
		{
			DemoLog.sample(7);
		}
	}
}
