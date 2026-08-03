package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.TestListener;

@Listeners(TestListener.class)
public class AppTest extends BaseTest {

    @Test
    public void verifyChromeLaunch() {
        pages.appTestingPage().openChrome();
        // pages.appTestingPage().APIDemoApp();
    }

    @Test
    public void verifySendMessages() {
        pages.appTestingPage().SendMessages();
    }
}
