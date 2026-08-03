package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentManager {


    private static ExtentReports extent;

    private static ExtentTest test;



    public static ExtentReports getReport() {


        if (extent == null) {


            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "test-output/ExtentReport.html"
                    );


            extent = new ExtentReports();


            extent.attachReporter(spark);


            // Environment Details

            extent.setSystemInfo(
                    "Project",
                    "Mobile Automation"
            );


            extent.setSystemInfo(
                    "Tester",
                    "Amir"
            );


            extent.setSystemInfo(
                    "Platform",
                    "Android"
            );


            extent.setSystemInfo(
                    "Automation Tool",
                    "Appium"
            );


            extent.setSystemInfo(
                    "Framework",
                    "TestNG"
            );


        }


        return extent;

    }



    // Create Test Case in Report

    public static ExtentTest createTest(String testName) {


        test =
                getReport()
                .createTest(testName);


        return test;

    }



    // Get Current Running Test

    public static ExtentTest getTest() {


        return test;

    }



    // Generate Report

    public static void flushReport() {


        if(extent != null) {


            extent.flush();

        }

    }

}