package locators;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class MyDemoAppLocators {
	 
	 public static final By MyDemosApp =
	            AppiumBy.accessibilityId("My Demo App");
	       	 
	 
	 public static final By successMsg  =
	            AppiumBy.accessibilityId("title");
	 
	 public static final By ProductTite  =
	            AppiumBy.xpath("//android.widget.TextView[@content-desc='Product Title' and @text='Sauce Labs Backpack']");

}
