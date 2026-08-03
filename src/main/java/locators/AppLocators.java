package locators;
import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class AppLocators {

	 public static final By CHROME =
	            AppiumBy.accessibilityId("Chrome");
	 
	 public static final By APIDemosApp =
	            AppiumBy.accessibilityId("API Demos");
	 
	 public static final By Messages =
	            AppiumBy.accessibilityId("Messages");
	 
	 public static final By StartChat =
	            AppiumBy.accessibilityId("Start chat");
	 
	 public static final By CONTACT_NAME_SEARCH_BOX =
		        AppiumBy.xpath("//android.widget.EditText[@resource-id='ContactSearchField']");
	 
	 public static By CONTACT_NAME(String contactName) {
		    return AppiumBy.xpath("//android.widget.TextView[contains(@text,'" + contactName + "')]");
		}
	 
	 public static final By TEXT_MESSAGE =
		        AppiumBy.id("com.google.android.apps.messaging:id/compose_message_text");
	 
	 public static final By MESSAGE_SEND_BTN =
			 AppiumBy.accessibilityId("Send message");
	 
	 
}