package DataProvider;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

public class DataProviderDemo {
	WebDriver driver;

	@BeforeMethod
	public void setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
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
			Assert.assertEquals(actualtitle, expectetitle, "Test case failed due to message mismatch");
		} else if (isTrue.equals("2")) {
			WebElement invaliderror = driver.findElement(By.id("error"));
			AssertJUnit.assertTrue(invaliderror.getText().equals("Your username is invalid!"));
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
