package pages.oldpage;

import java.net.URL;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBasicsVirtualDevice {private AndroidDriver driver;
private AppiumDriverLocalService service;

// true = Start Appium from code
// false = Start Appium manually from CMD
private static final boolean START_APPIUM_SERVER = false;

// ==========================
// Start Appium Server
// ==========================
public void startAppiumServer() {

    service = new AppiumServiceBuilder()
            .usingPort(4723)
            .build();

    service.start();

    System.out.println("========== Appium Server Started ==========");
}

// ==========================
// Stop Appium Server
// ==========================
public void stopAppiumServer() {

    if (service != null && service.isRunning()) {
        service.stop();
        System.out.println("========== Appium Server Stopped ==========");
    }
}

@BeforeTest
public void setup() throws Exception {

    if (START_APPIUM_SERVER) {
        //startAppiumServer();
        Thread.sleep(3000);
    }

    UiAutomator2Options options = new UiAutomator2Options();

    options.setPlatformName("Android");
    options.setAutomationName("UiAutomator2");
    options.setPlatformVersion("14");
    options.setDeviceName("emulator-5554");
    options.setUdid("emulator-5554");

    // Launch Chrome
    options.setAppPackage("com.google.android.apps.nexuslauncher");
    options.setAppActivity(".NexusLauncherActivity");
    
    options.setAutoGrantPermissions(true);
    options.setNewCommandTimeout(Duration.ofSeconds(300));

    options.setNoReset(false);
    driver = new AndroidDriver(
            new URL("http://127.0.0.1:4723"),
            options);

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    // Wait until the app launches
    Thread.sleep(5000);

    System.out.println("Current Package : " + driver.getCurrentPackage());
    System.out.println("Current Activity: " + driver.currentActivity());
}

@Test
public void verifyAppLaunch() {

    System.out.println("========== Test Started ==========");

    Assert.assertNotNull(driver, "Driver initialization failed");

    String currentPackage = driver.getCurrentPackage();
    String currentActivity = driver.currentActivity();

    System.out.println("Current Package  : " + currentPackage);
    System.out.println("Current Activity : " + currentActivity);

    Assert.assertEquals(currentPackage,
            "com.google.android.apps.nexuslauncher",
            "Chrome App is not launched");

    System.out.println("========== Phone App Launched Successfully ==========");
}

@AfterTest
public void tearDown() {

    if (driver != null) {
        driver.quit();
        System.out.println("========== Driver Closed ==========");
    }

    if (START_APPIUM_SERVER) {
        //stopAppiumServer();
    }
}
}