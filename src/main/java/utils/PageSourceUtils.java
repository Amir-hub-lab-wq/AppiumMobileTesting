package utils;


import java.io.File;
import java.io.FileWriter;

import org.apache.logging.log4j.Logger;

import io.appium.java_client.AppiumDriver;



public class PageSourceUtils {


    private static Logger logger =
            LoggerUtils.getLogger(PageSourceUtils.class);



    public static String capturePageSource(
            AppiumDriver driver,
            String testName) {


        try {


            // Create screenshots folder if not available

            File folder =
                    new File("screenshots");


            if(!folder.exists()) {

                folder.mkdirs();

            }



            String path =
                    "screenshots/"
                    + testName
                    + "_PageSource.xml";



            logger.info(
                    "Capturing page source for : "
                    + testName
            );



            String source =
                    driver.getPageSource();



            File file =
                    new File(path);



            FileWriter writer =
                    new FileWriter(file);



            writer.write(source);


            writer.close();




            logger.info(
                    "Page source saved successfully : "
                    + file.getAbsolutePath()
            );



            return file.getAbsolutePath();



        }
        catch(Exception e) {



            logger.error(
                    "Page source capture failed"
            );


            logger.error(
                    e.getMessage()
            );



            return null;

        }

    }

}