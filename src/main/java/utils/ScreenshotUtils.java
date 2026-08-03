package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;

import io.appium.java_client.android.AndroidDriver;

public class ScreenshotUtils {


    public static String capture(AndroidDriver driver, String testName) {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss")
                .format(new Date());

        String folderPath = System.getProperty("user.dir")
                + "/screenshots/";

        String filePath = folderPath 
                + testName + "_" + timestamp + ".png";


        try {

            // Create folder if not exists
            File folder = new File(folderPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }


            File source = driver.getScreenshotAs(OutputType.FILE);

            File destination = new File(filePath);


            FileUtils.copyFile(source, destination);


            System.out.println("Screenshot saved: " + filePath);


        } catch (Exception e) {

            System.out.println("Screenshot Failed: "
                    + e.getMessage());

        }


        return filePath;
    }
}