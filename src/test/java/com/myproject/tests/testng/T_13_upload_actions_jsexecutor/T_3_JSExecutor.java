package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.utilities.Driver;
import com.myproject.utilities.BrowserUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class T_3_JSExecutor {

    @Test
    public void JSExecutorTest() {
        Driver.getDriver().get("https://practice.cydeo.com/infinite_scroll");

        //((JavascriptExecutor)Driver.getDriver()).executeScript("window.scrollBy(0,750)");

        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();

        for (int i = 0; i < 10; i++) {
            BrowserUtils.sleep(2);

            js.executeScript("window.scrollBy(0,750)");
        }

        for (int i = 0; i < 10; i++) {
            BrowserUtils.sleep(2);

            js.executeScript("window.scrollBy(0,-750)");
        }



    }
}
