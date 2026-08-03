package pages;




import org.testng.Assert;

import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.AndroidDriver;
import locators.MyDemoAppLocators;
import utils.MobileActions;

public class MyDemoAppPage {

	//private AndroidDriver driver;
	public static AndroidDriver driver;
    private MobileActions action;

    public MyDemoAppPage(AndroidDriver driver) {

        this.driver = driver;
        this.action = new MobileActions(driver);
    }

    public void OpenDemoApp() {
    	action.swipeUp();
    	action.waitForSeconds(5);
    	action.click(MyDemoAppLocators.MyDemosApp);
    	action.waitForSeconds(3);
    	Assert.assertTrue(action.verifyText(MyDemoAppLocators.successMsg, "Products"),"Text validation failed.");
    	action.waitForSeconds(2);
        String productTitle = action.getText(MyDemoAppLocators.ProductTite);
        System.out.println("Product Title: " + productTitle);
        action.waitForSeconds(2);
    	
    }
    
    public void RealDevice() {
    	action.swipeUp();
    	action.waitForSeconds(5);

    	
    }
}