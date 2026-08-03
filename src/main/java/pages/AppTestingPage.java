package pages;


import io.appium.java_client.android.AndroidDriver;

import constants.AppConstants;
import locators.AppLocators;
import utils.ConfigReader;
import utils.MobileActions;
import utils.VerificationUtils;


public class AppTestingPage {


    private AndroidDriver driver;

    private MobileActions action;



    public AppTestingPage(AndroidDriver driver) {

        this.driver = driver;

        this.action = new MobileActions(driver);

    }



    public void openChrome() {


        action.click(
                AppLocators.CHROME
        );


        VerificationUtils.verifyApp(
                driver,
                AppConstants.CHROME_PACKAGE
        );

    }



    public void APIDemoApp() {


        action.swipeUp();


        action.waitForSeconds(2);


        action.click(
                AppLocators.APIDemosApp
        );


        action.waitForSeconds(3);

    }



    public void SendMessages() {


        action.click(
                AppLocators.Messages
        );


        action.waitForSeconds(2);



        action.verifyElementDisplayed(
                AppLocators.StartChat
        );



        action.click(
                AppLocators.StartChat
        );



        action.waitForSeconds(2);



        action.verifyElementDisplayed(
                AppLocators.CONTACT_NAME_SEARCH_BOX
        );



        action.sendKeys(
                AppLocators.CONTACT_NAME_SEARCH_BOX,
                ConfigReader.getProperty("ContactName")
        );



        action.waitForSeconds(2);



        action.click(
                AppLocators.CONTACT_NAME(
                        ConfigReader.getProperty("ContactName")
                )
        );



        action.waitForSeconds(2);



        action.sendKeys(
                AppLocators.TEXT_MESSAGE,
                ConfigReader.getProperty("TextMessage")
        );

//        WebElement sendBtn = driver.findElement(
//                AppiumBy.accessibilityId("Send message"));
//
//        driver.executeScript(
//                "mobile: clickGesture",
//                Map.of(
//                        "elementId",
//                        ((RemoteWebElement) sendBtn).getId()
//                ));

        action.tap(
                1149,
                2608
        );


    }


}