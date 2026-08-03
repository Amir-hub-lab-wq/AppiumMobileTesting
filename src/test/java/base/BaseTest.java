package base;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import DriverFactory.DriverFactory;
import config.MobileConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import pageManager.PageManager;

public class BaseTest {

    protected WebDriverWait wait;
    protected PageManager pages;

    @BeforeTest
    public void setup() throws Exception {

        UiAutomator2Options options =
                MobileConfig.getOptions();

        AndroidDriver driver = new AndroidDriver(
                new URL(MobileConfig.getAppiumServer()),
                options
        );

        DriverFactory.setDriver(driver);

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        pages = new PageManager(driver);

        System.out.println("Driver Connected");
    }


    @AfterTest
    public void tearDown() {

        if (DriverFactory.getDriver() != null) {
            DriverFactory.getDriver().quit();
        }
    }
}