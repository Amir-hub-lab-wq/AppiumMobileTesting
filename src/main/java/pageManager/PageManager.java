package pageManager;


import io.appium.java_client.android.AndroidDriver;

import pages.AppTestingPage;
import pages.MyDemoAppPage;


public class PageManager {


    private final AndroidDriver driver;


    private AppTestingPage appTestingPage;

    private MyDemoAppPage myDemoAppPage;



    public PageManager(AndroidDriver driver) {

        this.driver = driver;

    }



    public AppTestingPage appTestingPage() {


        if (appTestingPage == null) {

            appTestingPage = new AppTestingPage(driver);

        }


        return appTestingPage;

    }



    public MyDemoAppPage myDemoAppPage() {


        if (myDemoAppPage == null) {

            myDemoAppPage = new MyDemoAppPage(driver);

        }


        return myDemoAppPage;

    }


}