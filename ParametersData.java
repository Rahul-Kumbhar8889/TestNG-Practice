package com.parameters;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;


public class ParametersData {

	WebDriver driver;

	@Parameters({"browser", "url"})
	@BeforeMethod
	public void setup(String brName, String URL) throws InterruptedException {
		if (brName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (brName.equalsIgnoreCase("IE")) {
			driver = new InternetExplorerDriver();
		}
		driver.get(URL);
		Thread.sleep(2000);
	}

	@AfterMethod
	public void teraDown() {
		driver.quit();
	}

	@Test(dataProvider = "LoginTestData")
	public void testLoginpage(String username, String password, String isTrue) throws InterruptedException {
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.id("submit")).click();
		Thread.sleep(3000);

		String actualtitle = driver.getTitle();
		String expectetitle = "Logged In Successfully | Practice Test Automation";

		if (isTrue.equals("1")) {
			Assert.assertEquals(actualtitle, expectetitle, "Test Case failed due to title mismatch");
		} else if (isTrue.equals("2")) {
			WebElement invaliderror = driver.findElement(By.id("error"));
			Assert.assertTrue(invaliderror.getText().equals("Your username is invalid!"));
		}else {
			System.out.println("Invalid Browser");
		}

	}

	@Test
	@DataProvider(name = "LoginTestData")
	public String[][] testData() {
		String data[][] = new String[3][3];

		// set 1
		data[0][0] = "student";
		data[0][1] = "Password123";
		data[0][2] = "1";

		// set 2
		data[1][0] = "student243";
		data[1][1] = "password456";
		data[1][2] = "2";

		// set 1
		data[2][0] = "@#%^&";
		data[2][1] = "%^&*";
		data[2][2] = "2";

		return data;

	}

}
