package com.qa.orangehrm.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.utils.Constants;

public class DashboardPageTest extends BaseTest {
	

	@BeforeClass
	public void DashboardTestSetup() {
		dashPage = lgPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test(priority=1)
	public void verifyDashboardTitle() {
		String title = dashPage.getDashboardTitle();
		Assert.assertEquals(title, Constants.DASHBOARD_TITLE,"The Dashboard page title is incorrect");
	}
	
	@Test(priority=2)
	public void verifyDashboardHeadert() {
		String header = dashPage.getDashboardHeader();
		Assert.assertEquals(header, Constants.DASHBOARD_HEADER,"The Dashboard page header is incorrect");
		
	}
	
	@Test(priority=3)
	public void verifyMainMenuItems() {
		List<String> mainMenuItems = dashPage.getMainMenuItems();
		System.out.println("The Main menu items are: ");
		mainMenuItems.stream().forEach(e -> System.out.println(e));
		Assert.assertEquals(mainMenuItems, Constants.DASHBOARD_MENU_ITEMS, "The Main Menu displayed in the Dashboard page is incorrect");
	}
	
	@Test(priority=4)
	public void verifyWidgetNames() {
		List<String> widgetNames = dashPage.getWidgetNames();
		System.out.println("The Widget Names are: ");
		widgetNames.stream().forEach(ele-> System.out.println(ele));
		Assert.assertEquals(widgetNames, Constants.DASHBOARD_WIDGET_NAMES, "The Widgets displayed in the Dashboard page is incorrect");
	}
	
	@Test(priority=5)
	public void clickingMainMenuItems(){
		String menuItem = "Admin";
		String header = dashPage.clickOnMenuItems(menuItem);
		Assert.assertTrue(header.contains(menuItem), "The header is incorrect");
	}

}
