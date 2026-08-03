package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import DriverFactory.DriverFactory;
import base.BaseTest;
import listeners.TestListener;
import pages.MyDemoAppPage;


@Listeners(TestListener.class)
public class MyDemoAppTest extends BaseTest {


    @Test
    public void AddToCart() {
        MyDemoAppPage demoApp = new MyDemoAppPage(
                DriverFactory.getDriver()
        );
        // demoApp.OpenDemoApp();
        demoApp.RealDevice();
    }
}