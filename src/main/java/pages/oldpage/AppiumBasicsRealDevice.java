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

public class AppiumBasicsRealDevice {

    private AndroidDriver driver;
    private AppiumDriverLocalService service;

    // true = Start/Stop Appium from code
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
            startAppiumServer();
            Thread.sleep(3000);
        }

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        // Emulator
        options.setPlatformVersion("14");
        options.setDeviceName("emulator-5554");
        options.setUdid("emulator-5554");

        // If using Real Device, comment the above and use:
        /*
        options.setPlatformVersion("16");
        options.setDeviceName("RMX5101");
        options.setUdid("d24e5ecf");
        */

        // Flipkart App
        options.setAppPackage("com.flipkart.android");
        options.setAppActivity("com.flipkart.android.SplashActivity");

        options.setNoReset(true);
        options.setAutoGrantPermissions(true);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        Thread.sleep(5000);

        driver.activateApp("com.flipkart.android");

        Thread.sleep(3000);

        System.out.println("========== Flipkart App Launched ==========");
    }

    @Test
    public void verifyAppLaunch() throws Exception {

        System.out.println("========== Test Started ==========");

        Assert.assertNotNull(driver, "Driver initialization failed");

        Thread.sleep(3000);

        String currentPackage = driver.getCurrentPackage();
        String currentActivity = driver.currentActivity();

        System.out.println("Current Package  : " + currentPackage);
        System.out.println("Current Activity : " + currentActivity);

        Assert.assertEquals(currentPackage,
                "com.flipkart.android",
                "Flipkart App is not launched");

        System.out.println("========== Flipkart App Launched Successfully ==========");
    }

    @AfterTest
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("========== Driver Closed ==========");
        }

        if (START_APPIUM_SERVER) {
            stopAppiumServer();
        }
    }
}

