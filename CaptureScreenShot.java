package com.selenium.Screenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShot {

	public void capture() throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.nasa.gov/");

		TakesScreenshot tks = (TakesScreenshot) driver;
		File source = tks.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\Users\\Abcom\\Desktop\\ScreenShotbySelenium\\capture.png");

		System.out.println("ScreenShot takes Successfully");
		Thread.sleep(2000);
		driver.quit();

		org.openqa.selenium.io.FileHandler.copy(source, target);
	}
}
