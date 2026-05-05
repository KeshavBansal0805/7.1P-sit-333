package web.service;

import java.io.File;
import java.time.Duration;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginServiceTest {

	private WebDriver driver;

	@Before
	public void setup() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");

		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@After
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}

	private void sleep(long sec) {
		try {
			Thread.sleep(sec * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private void openLoginPage() {
		File loginPage = new File("pages/login.html");

		if (!loginPage.exists()) {
			loginPage = new File("../pages/login.html");
		}

		if (!loginPage.exists()) {
			Assert.fail("login.html file not found. Please check pages folder.");
		}

		driver.navigate().to(loginPage.toURI().toString());
	}

	private void doLogin(String username, String password, String dob, String expectedTitle) {
		openLoginPage();

		WebElement usernameBox = driver.findElement(By.id("username"));
		usernameBox.clear();
		usernameBox.sendKeys(username);

		WebElement passwordBox = driver.findElement(By.id("passwd"));
		passwordBox.clear();
		passwordBox.sendKeys(password);

		// Date field fix: directly set value using JavaScript
		WebElement dobBox = driver.findElement(By.id("dob"));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].value = arguments[1];", dobBox, dob);

		WebElement submitButton = driver.findElement(By.cssSelector("[type=submit]"));
		submitButton.click();

		sleep(2);

		String title = driver.getTitle();
		System.out.println("Page title is: " + title);

		Assert.assertEquals(expectedTitle, title);
	}

	@Test
	public void testLoginSuccess() {
		doLogin("keshav", "Keshav@123", "2005-09-08", "success");
	}

	@Test
	public void testLoginWrongUsername() {
		doLogin("wrong", "Keshav@123", "2005-09-08", "fail");
	}

	@Test
	public void testLoginWrongPassword() {
		doLogin("keshav", "wrongpass", "2005-09-08", "fail");
	}

	@Test
	public void testLoginWrongDob() {
		doLogin("keshav", "Keshav@123", "2004-09-08", "fail");
	}

	@Test
	public void testLoginEmptyUsername() {
		doLogin("", "Keshav@123", "2005-09-08", "fail");
	}
}