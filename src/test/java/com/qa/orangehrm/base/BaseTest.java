package com.qa.orangehrm.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.qa.orangehrm.factory.DriverFactory;
import com.qa.orangehrm.pages.DashboardPage;
import com.qa.orangehrm.pages.LoginPage;

public class BaseTest {

	DriverFactory dFact;
	public Properties prop;
	WebDriver driver;
	public LoginPage lgPage;
	public DashboardPage dashPage;

	@BeforeTest
	public void setUp() {

		dFact = new DriverFactory();
		prop = dFact.init_prop();
		driver = dFact.init_browser(prop);
		lgPage = new LoginPage(driver);

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
