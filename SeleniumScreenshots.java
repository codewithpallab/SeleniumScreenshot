package com.Shreenshots;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class SeleniumScreenshots {
	
	WebDriver driver ;
	String Url ="http://www.google.com";
	
	@Test
	public void Setup() throws Exception {
		driver = new ChromeDriver();
		driver.navigate().to(Url);
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	
	File src =((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	FileUtils.copyFile(src,  new File("./Screenshots/ABCD.png"));
		driver.quit();
		
	}

}
