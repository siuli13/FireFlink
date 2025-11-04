package com.flipkart.BaseClassUtility;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.flipkart.Generic.FileUtility.PropertiesFileUtility;
import com.flipkart.Generic.webDriverUtility.WebDriverUtility;
import com.flipkart.ObjectRepository.LoginPage;

public class BaseClass {
	public WebDriver driver = null;
	public static WebDriver sDriver;

	WebDriverUtility wUtil = new WebDriverUtility();
	PropertiesFileUtility pUtil = new PropertiesFileUtility();

	@BeforeSuite(groups = {"smokeTest", "regressionTest"})
	public void configBS() {
		Reporter.log("Established the DB Connectivity", true);
	}

	@AfterSuite(groups = {"smokeTest", "regressionTest"})
	public void configAS() {
		Reporter.log("Closed the DB Connectivity", true);
	}

	// if we don't need any pre condition we dont need to use @beforetest and @aftertest
	
	@BeforeTest(groups = {"smokeTest", "regressionTest"})
	public void configBT() {
		Reporter.log("Pre-condition", true);
	}

	@AfterTest(groups = {"smokeTest", "regressionTest"})
	public void configAT() {
		Reporter.log("Post-condition", true);
	}

//	@Parameters("browser")
	
	@BeforeClass(groups = {"smokeTest", "regressionTest"})
	
//	public void configBC( String browser) throws IOException { (for parallel cross browser execution)
	
	public void configBC() throws IOException {
//		String BROWSER=browser;
		String BROWSER = pUtil.readDataFromPropertiesFile("browser");

		if (BROWSER.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(options);
		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sDriver = driver;
		driver.manage().window().maximize();
		wUtil.waitForPageToLoad(driver);
		String URL = pUtil.readDataFromPropertiesFile("url");
		driver.get(URL);
		Reporter.log("Navigate to NinzaCRM", true);

	}

	@AfterClass(groups = {"smokeTest", "regressionTest"})
	public void configAC() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

	@BeforeMethod(groups = {"smokeTest", "regressionTest"})
	public void configBM() throws IOException, InterruptedException {
		String MOBILENO = pUtil.readDataFromPropertiesFile("mobileno");
		LoginPage lp = new LoginPage(driver);
		Thread.sleep(5000);
//		wUtil.waitForElementToBeClickable(driver, lp.getlogin());
		lp.getlogin().click();
		lp.getMobileNo().sendKeys(MOBILENO);
		lp.getReqOtp().click();
		Thread.sleep(20000);
		
		Reporter.log("Successfully logged in", true);

	}

	@AfterMethod(groups = {"smokeTest", "regressionTest"})
	public void configAM() {
//		HomePage hp = new HomePage(driver);
//		hp.getProfile().click();
//		hp.getlogout().click();
	}

}