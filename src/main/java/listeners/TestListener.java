package listeners;


import java.io.File;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;

import DriverFactory.DriverFactory;
import reports.ExtentManager;
import utils.PageSourceUtils;
import utils.ScreenshotUtils;



public class TestListener implements ITestListener {


    private ExtentTest test;



    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getReport();
        System.out.println("Test Execution Started");
    }



    @Override
    public void onTestStart(ITestResult result) {
        test = ExtentManager.createTest(
                result.getMethod()
                .getMethodName()
        );
        test.info(
                "Test Started : "
                + result.getMethod()
                .getMethodName()
        );
        System.out.println(
                "Test Started : "
                + result.getMethod()
                .getMethodName()
        );
    }





    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass(
                "TEST STATUS : PASS"
        );
        test.pass(
                "Test completed successfully"
        );
        // Keeping your existing screenshot logic
        captureScreenshot(result);



        System.out.println(
                "Test Passed : "
                + result.getMethod()
                .getMethodName()
        );

    }






    @Override
    public void onTestFailure(ITestResult result) {


        test.fail(
                "TEST STATUS : FAIL"
        );



        Throwable error =
                result.getThrowable();



        if(error != null) {


            String message =
                    error.getMessage();



            if(message != null) {


                String shortError =
                        message.split("\n")[0];


                test.fail(
                        "Error : "
                        + shortError
                );

            }

        }



        // Existing Screenshot capture
        captureScreenshot(result);



        // NEW: Page Source capture
        capturePageSource(result);



        System.out.println(
                "Test Failed : "
                + result.getMethod()
                .getMethodName()
        );

    }






    @Override
    public void onTestSkipped(ITestResult result) {


        test.skip(
                "TEST STATUS : SKIPPED"
        );


        System.out.println(
                "Test Skipped : "
                + result.getMethod()
                .getMethodName()
        );

    }






    // Existing Screenshot Method (No Change)

    private void captureScreenshot(ITestResult result) {


        try {


            String path =
                    ScreenshotUtils.capture(
                    DriverFactory.getDriver(),
                    result.getMethod()
                    .getMethodName()
            );



            if(path != null) {


                test.addScreenCaptureFromPath(
                        new File(path)
                        .getAbsolutePath()
                );

            }


        }
        catch(Exception e) {


            test.info(
                    "Screenshot capture failed : "
                    + e.getMessage()
            );

        }

    }






    // NEW Method: Capture Page Source

    private void capturePageSource(ITestResult result) {


        try {


            String xmlPath =
                    PageSourceUtils.capturePageSource(
                    DriverFactory.getDriver(),
                    result.getMethod()
                    .getMethodName()
            );



            if(xmlPath != null) {


                test.info(
                        "Page Source Saved : "
                        + xmlPath
                );

            }



        }
        catch(Exception e) {


            test.info(
                    "Page Source capture failed : "
                    + e.getMessage()
            );

        }

    }






    @Override
    public void onFinish(ITestContext context) {


        ExtentManager.flushReport();


        System.out.println(
                "Test Execution Finished"
        );

    }

}