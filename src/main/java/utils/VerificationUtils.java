package utils;

import org.apache.logging.log4j.Logger;

import io.appium.java_client.android.AndroidDriver;
import reports.ExtentManager;

public class VerificationUtils {

    private static Logger logger =
            LoggerUtils.getLogger(VerificationUtils.class);


    public static boolean verifyApp(
            AndroidDriver driver,
            String expectedPackage) {


        try {

            String actualPackage =
                    driver.getCurrentPackage();


            String currentActivity =
                    driver.currentActivity();


            logger.info(
                    "Expected Package : {}",
                    expectedPackage
            );


            logger.info(
                    "Actual Package : {}",
                    actualPackage
            );


            logger.info(
                    "Current Activity : {}",
                    currentActivity
            );


            ExtentManager.getTest()
                    .info(
                    "Expected Package : " + expectedPackage
            );


            ExtentManager.getTest()
                    .info(
                    "Actual Package : " + actualPackage
            );


            ExtentManager.getTest()
                    .info(
                    "Current Activity : " + currentActivity
            );


            if(actualPackage.equals(expectedPackage)) {


                logger.info(
                        "Application verification passed"
                );


                ExtentManager.getTest()
                        .pass(
                        "Application verified successfully"
                );


                return true;

            }
            else {


                logger.error(
                        "Application verification failed"
                );


                ExtentManager.getTest()
                        .fail(
                        "Application verification failed"
                );


                return false;

            }


        }
        catch(Exception e) {


            logger.error(
                    "Error while verifying application",
                    e
            );


            ExtentManager.getTest()
                    .fail(
                    "Verification Error : " + e.getMessage()
            );


            return false;

        }

    }

}