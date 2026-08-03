package utils;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



public class LoggerUtils {


    private static Logger logger;



    public static Logger getLogger(Class<?> clazz){


        logger =
                LogManager.getLogger(clazz);


        return logger;

    }

}