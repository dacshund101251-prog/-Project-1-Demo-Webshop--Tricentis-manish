package com.tricentis.demowebshop.testbase;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Created by Manish Chauhan
 */
public class BaseTest extends com.tricentis.demowebshop.utilities.Utility {

    String browser = "chrome";

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        selectBrowser(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }
}




