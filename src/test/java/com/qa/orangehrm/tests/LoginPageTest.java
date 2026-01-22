package com.qa.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.utils.Constants;


/**
 * @author yazharasiprabhakaran
 * This Test verifies the Login page title, url, existance of Forgot password link and the login functionality
 */
public class LoginPageTest extends BaseTest{

	@Test(priority = 1)
	public void loginPageTitleTest() {
		String title = lgPage.getPageTitle();
		System.out.println("The login page title is: " + title);
		Assert.assertEquals(title, Constants.LOGIN_PAGE_TITLE, "The login page title is incorrect");
	}

	@Test(priority = 2)
	public void loginPageUrlTest() {
		String url = lgPage.getCurrentPageUrl();
		System.out.println("The login page url is: " + url);
		Assert.assertEquals(url, Constants.LOGIN_PAGE_URL, "The login page URL is incorrect");
	}
	
	@Test(priority = 3)
	public void presenceOfForgotPwdLinkTest() {
		boolean flag = lgPage.isForgotPwdLinkExists();
		Assert.assertTrue(flag, "The Forgot password link is not displayed in the Login page");
	}

	@Test(priority = 4)
	public void loginTest() {
		lgPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	public void logoutTest() {
		lgPage.doLogout();
	}


}
