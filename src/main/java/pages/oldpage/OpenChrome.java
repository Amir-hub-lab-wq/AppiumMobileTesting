package pages.oldpage;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenChrome {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public OpenChrome(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openChrome() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("Chrome"))).click();
        System.out.println("Current Package : " + driver.getCurrentPackage());
        System.out.println("Current Activity: " + driver.currentActivity());
        Assert.assertEquals(driver.getCurrentPackage(),
                "com.android.chrome");
    }

    public void openApiDemoApp() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("API Demos"))).click();
        System.out.println("Current Package : " + driver.getCurrentPackage());
        System.out.println("Current Activity: " + driver.currentActivity());
    }
}