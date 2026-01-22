package com.qa.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.orangehrm.utils.Constants;
import com.qa.orangehrm.utils.ElementUtils;

public class LoginPage {

	private ElementUtils elUtil;
	WebDriver driver;

	// 1. Private By Locators
	By username = By.name("username");
	By password = By.name("password");
	By submitBtn = By.xpath("//button[@type='submit']");
	By forgotPwdLink = By.xpath("//div[@class='orangehrm-login-forgot']/p[contains(@class,'login-forgot')]");
	By headerText = By.xpath("//h6[text()='Dashboard']");
	By user_dropdownBtn = By.xpath("//i[contains(@class,'userdropdown-icon')]");
	By logoutLink = By.linkText("Logout");

	// 2. Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		elUtil = new ElementUtils(driver);
	}

	// 3. Page actions

	public String getPageTitle() {
		return elUtil.waitForTitle(5, Constants.LOGIN_PAGE_TITLE);
	}

	public String getCurrentPageUrl() {
		return elUtil.getPageUrl();
	}

	public boolean isForgotPwdLinkExists() {
		elUtil.waitForElementVisible(submitBtn, 5);
		return elUtil.doIsDisplayed(forgotPwdLink);
	}

	public DashboardPage doLogin(String un, String pwd) {
		elUtil.waitForElementVisible(username,5);
		elUtil.doSendKeys(username, un);
		elUtil.doSendKeys(password, pwd);
		elUtil.doClick(submitBtn);
		elUtil.waitForElementVisible(headerText, 5);
		return new DashboardPage(driver);
	}
	
	public void doLogout() {
		elUtil.doClick(user_dropdownBtn);
		elUtil.doClick(logoutLink);
		elUtil.waitForElementVisible(username,5);
	}

}
