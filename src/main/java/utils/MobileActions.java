package utils;


import java.time.Duration;
import java.util.Arrays;
import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import DriverFactory.DriverFactory;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import reports.ExtentManager;




public class MobileActions {

	
	
	
	

    private AppiumDriver driver;

    private WebDriverWait wait;


    // Log4j Logger
    private Logger logger =
            LoggerUtils.getLogger(MobileActions.class);



    public MobileActions(AppiumDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        logger.info("MobileActions initialized");

    }


    
    


    // ==========================
    // Click Element
    // ==========================

    public void click(By locator) {


        try {


            logger.info(
                    "Clicking element : " + locator
            );


            ExtentManager.getTest()
                    .info(
                    "Action : Click Element"
            );


            ExtentManager.getTest()
                    .info(
                    "Locator : " + locator
            );



            wait.until(
                    ExpectedConditions
                    .elementToBeClickable(locator)
            )
            .click();



            logger.info(
                    "Element clicked successfully : "
                    + locator
            );



            ExtentManager.getTest()
                    .pass(
                    "PASS : Element clicked successfully"
            );


        }
        catch(Exception e) {


            logger.error(
                    "Click failed : "
                    + locator
            );


            logger.error(
                    e.getMessage()
            );



            ExtentManager.getTest()
                    .fail(
                    "FAIL : Unable to click element"
            );


            ExtentManager.getTest()
                    .fail(
                    "Locator : " + locator
            );


            ExtentManager.getTest()
                    .fail(
                    "Error : " + e.getMessage()
            );


            throw e;

        }

    }




 // ==========================
 // Send Keys and Press Enter
 // ==========================

 public void sendKeysEnter(By locator, String text) {

     try {

         logger.info(
                 "Entering text : "
                 + text
                 + " into "
                 + locator
                 + " and pressing Enter"
         );

         ExtentManager.getTest()
                 .info("Action : Enter Text and Press Enter");

         ExtentManager.getTest()
                 .info("Locator : " + locator);

         WebElement element =
                 wait.until(
                         ExpectedConditions
                                 .visibilityOfElementLocated(locator)
                 );

         element.clear();

         element.sendKeys(text, Keys.ENTER);

         logger.info(
                 "Text entered successfully and Enter key pressed"
         );

         ExtentManager.getTest()
                 .pass("PASS : Text entered successfully and Enter key pressed");

     }
     catch (Exception e) {

         logger.error(
                 "SendKeysEnter failed : "
                 + locator,
                 e
         );

         ExtentManager.getTest()
                 .fail("FAIL : Text entry and Enter action failed");

         ExtentManager.getTest()
                 .fail("Locator : " + locator);

         ExtentManager.getTest()
                 .fail("Error : " + e.getMessage());

         throw e;
     }

 }


    // ==========================
    // Send Keys
    // ==========================

    public void sendKeys(By locator, String text) {


        try {


            logger.info(
                    "Entering text : "
                    + text
                    + " into "
                    + locator
            );



            ExtentManager.getTest()
                    .info(
                    "Action : Enter Text"
            );


            ExtentManager.getTest()
                    .info(
                    "Locator : "
                    + locator
            );



            WebElement element =
                    wait.until(
                    ExpectedConditions
                    .visibilityOfElementLocated(locator)
            );



            element.clear();

            element.sendKeys(text);



            logger.info(
                    "Text entered successfully"
            );



            ExtentManager.getTest()
                    .pass(
                    "PASS : Text entered successfully"
            );


        }
        catch(Exception e) {



            logger.error(
                    "SendKeys failed : "
                    + locator
            );


            logger.error(
                    e.getMessage()
            );



            ExtentManager.getTest()
                    .fail(
                    "FAIL : Text entry failed"
            );


            ExtentManager.getTest()
                    .fail(
                    "Locator : " + locator
            );


            ExtentManager.getTest()
                    .fail(
                    "Error : " + e.getMessage()
            );


            throw e;

        }

    }







    // ==========================
    // Get Text
    // ==========================

    public String getText(By locator) {


        try {


            logger.info(
                    "Getting text from : "
                    + locator
            );



            String text =
                    wait.until(
                    ExpectedConditions
                    .visibilityOfElementLocated(locator)
            )
            .getText();



            logger.info(
                    "Text received : "
                    + text
            );



            ExtentManager.getTest()
                    .pass(
                    "PASS : Text fetched - "
                    + text
            );



            return text;


        }
        catch(Exception e) {


            logger.error(
                    "Get Text failed : "
                    + locator
            );


            ExtentManager.getTest()
                    .fail(
                    "FAIL : Unable to get text"
            );


            ExtentManager.getTest()
                    .fail(
                    "Locator : "
                    + locator
            );


            throw e;

        }

    }





 // ==========================
 // Verify Element Displayed
 // ==========================

 public boolean verifyElementDisplayed(By locator) {

     try {

         boolean status = driver.findElement(locator).isDisplayed();

         if (status) {

             logger.info("Element displayed : {}", locator);

             ExtentManager.getTest()
                     .pass("PASS : Element displayed");

             ExtentManager.getTest()
                     .info("Locator : " + locator);

         } else {

             logger.error("Element not displayed : {}", locator);

             ExtentManager.getTest()
                     .fail("FAIL : Element not displayed");

             ExtentManager.getTest()
                     .info("Locator : " + locator);

         }

         return status;

     } catch (Exception e) {

         logger.error("Verify element displayed failed", e);

         ExtentManager.getTest()
                 .fail("FAIL : Element not found");

         ExtentManager.getTest()
                 .fail("Locator : " + locator);

         throw e;
     }
 }
    

    // ==========================
    // Verify Text
    // ==========================

    public boolean verifyText(
            By locator,
            String expectedText) {



        try {


            String actualText =
                    getText(locator);



            boolean status =
                    actualText.equals(expectedText);



            if(status) {


                logger.info(
                        "Text verification passed"
                );


                ExtentManager.getTest()
                        .pass(
                        "PASS : Text Verified"
                );


            }
            else {


                logger.error(
                        "Text mismatch"
                );


                ExtentManager.getTest()
                        .fail(
                        "FAIL : Text mismatch"
                );


                ExtentManager.getTest()
                        .fail(
                        "Expected : "
                        + expectedText
                );


                ExtentManager.getTest()
                        .fail(
                        "Actual : "
                        + actualText
                );

            }



            return status;


        }
        catch(Exception e) {


            logger.error(
                    "Verify text failed"
            );


            throw e;

        }

    }




    public void hideKeyboardIfShown() {

        try {

            AndroidDriver driver = DriverFactory.getDriver();

            if (driver.isKeyboardShown()) {

                driver.hideKeyboard();

                logger.info("Keyboard hidden successfully");

            } else {

                logger.info("Keyboard is not displayed, skip hide keyboard");

            }

        } catch (Exception e) {

            logger.warn("Unable to hide keyboard: " + e.getMessage());

        }
    }



    // ==========================
    // Swipe Up
    // ==========================

    public void swipeUp() {


        try {


            logger.info(
                    "Performing Swipe Up"
            );



            ExtentManager.getTest()
                    .info(
                    "Action : Swipe Up"
            );



            Dimension size =
                    driver.manage()
                    .window()
                    .getSize();



            int x =
                    size.width / 2;


            int startY =
                    (int)(size.height * 0.90);



            int endY =
                    (int)(size.height * 0.20);



            PointerInput finger =
                    new PointerInput(
                    PointerInput.Kind.TOUCH,
                    "finger"
            );



            Sequence swipe =
                    new Sequence(
                    finger,
                    1
            );



            swipe.addAction(
                    finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    x,
                    startY
            ));



            swipe.addAction(
                    finger.createPointerDown(
                    PointerInput.MouseButton.LEFT.asArg()
            ));



            swipe.addAction(
                    finger.createPointerMove(
                    Duration.ofMillis(1000),
                    PointerInput.Origin.viewport(),
                    x,
                    endY
            ));



            swipe.addAction(
                    finger.createPointerUp(
                    PointerInput.MouseButton.LEFT.asArg()
            ));



            driver.perform(
                    Arrays.asList(swipe)
            );



            logger.info(
                    "Swipe completed successfully"
            );



            ExtentManager.getTest()
                    .pass(
                    "PASS : Swipe Up completed"
            );


        }
        catch(Exception e) {


            logger.error(
                    "Swipe Up failed"
            );


            ExtentManager.getTest()
                    .fail(
                    "FAIL : Swipe Up failed"
            );


            throw e;

        }

    }








    // ==========================
    // Wait
    // ==========================

    public void waitForSeconds(int seconds) {


        try {


            logger.info(
                    "Waiting for "
                    + seconds
                    + " seconds"
            );


            Thread.sleep(
                    seconds * 1000L
            );



            ExtentManager.getTest()
                    .pass(
                    "PASS : Wait completed"
            );


        }
        catch(Exception e) {


            logger.error(
                    "Wait interrupted"
            );


            ExtentManager.getTest()
                    .fail(
                    "FAIL : Wait interrupted"
            );

        }

    }







    // ==========================
    // Hide Keyboard
    // ==========================

    public void hideKeyboard() {


        driver.navigate().back();


        logger.info(
                "Keyboard hidden"
        );


        ExtentManager.getTest()
                .pass(
                "PASS : Keyboard hidden"
        );

    }







    // ==========================
    // Press Back
    // ==========================

    public void pressBack() {


        driver.navigate().back();


        logger.info(
                "Back button pressed"
        );


        ExtentManager.getTest()
                .pass(
                "PASS : Back button pressed"
        );

    }

    

    
    
    public void tap(int x, int y) {

        AndroidDriver driver = DriverFactory.getDriver();

        PointerInput finger = new PointerInput(
                PointerInput.Kind.TOUCH,
                "finger"
        );

        Sequence tap = new Sequence(finger, 1);

        tap.addAction(
            finger.createPointerMove(
                Duration.ofMillis(0),
                PointerInput.Origin.viewport(),
                x,
                y
            )
        );

        tap.addAction(
            finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()
            )
        );

        tap.addAction(
            new Pause(finger, Duration.ofMillis(100))
        );

        tap.addAction(
            finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()
            )
        );

        driver.perform(Arrays.asList(tap));

        logger.info("Tapped on coordinate: " + x + "," + y);
    }
    
    
    
    
}