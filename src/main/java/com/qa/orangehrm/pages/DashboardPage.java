package com.qa.orangehrm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.orangehrm.utils.ElementUtils;

public class DashboardPage {
	
	ElementUtils eleUtil;
	
	private By dashHeader = By.xpath("//h6[contains(@class,'topbar-header')]");
	private By mainMenuItems = By.xpath("//span[contains(@class,'main-menu-item')]");
	private By widgetNames = By.xpath("//div[contains(@class,'widget-name')]/p");
	private String mainMenuItemString = "//span[contains(@class,'main-menu-item') and text() = '%s']";
	
	public DashboardPage(WebDriver driver) {
		eleUtil = new ElementUtils(driver);
	}
	
	public String getDashboardTitle() {
		return eleUtil.getPageTitle();
	}
	
	public String getDashboardHeader() {
		return eleUtil.doGetText(dashHeader);
	}
	
	public List<String> getMainMenuItems(){
		return eleUtil.getElementsTextList(mainMenuItems);
	}
	
	public List<String> getWidgetNames(){
		return eleUtil.getElementsTextList(widgetNames);
	}
	
	public String clickOnMenuItems(String menu){
		By mainMenuItem = By.xpath(String.format(mainMenuItemString, menu));
		eleUtil.doClick(mainMenuItem);
		eleUtil.waitForElementVisible(dashHeader, 5);
		return eleUtil.doGetText(dashHeader);
		
	}
	
	

}
