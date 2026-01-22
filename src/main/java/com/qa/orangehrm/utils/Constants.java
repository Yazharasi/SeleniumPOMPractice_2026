package com.qa.orangehrm.utils;

import java.util.Arrays;
import java.util.List;

public class Constants {

	public static final String LOGIN_PAGE_TITLE = "OrangeHRM";
	public static final String LOGIN_PAGE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

	public static final String DASHBOARD_TITLE = "OrangeHRM";
	public static final String DASHBOARD_HEADER = "Dashboard";

	public static final List<String> DASHBOARD_MENU_ITEMS = Arrays.asList("Admin", "PIM", "Leave", "Time",
			"Recruitment", "My Info", "Performance", "Dashboard", "Directory", "Maintenance", "Claim", "Buzz");

	public static final List<String> DASHBOARD_WIDGET_NAMES = Arrays.asList("Time at Work", "My Actions",
			"Quick Launch", "Buzz Latest Posts", "Employees on Leave Today", "Employee Distribution by Sub Unit",
			"Employee Distribution by Location");

}
