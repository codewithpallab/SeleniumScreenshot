package screenShotsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import library.Reusability;

public class TestScreenShots1 {

	
	@Test
	public void Browser() throws Exception{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login");
		driver.manage().window().maximize();
		
		Reusability.capturedScreenshot(driver, "A. Launch Application - TakeScreenshot");
		
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		Reusability.capturedScreenshot(driver, "B.Click Sign In Buttom - TakeScreenShot");
		
		driver.quit();
		
		
	}
	
	
}
