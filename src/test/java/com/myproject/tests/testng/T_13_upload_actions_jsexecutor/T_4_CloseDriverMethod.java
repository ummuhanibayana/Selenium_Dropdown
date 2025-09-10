package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.utilities.Driver;
import org.testng.annotations.Test;

public class T_4_CloseDriverMethod {

    @Test
    public void test1(){
        Driver.getDriver().get("https://www.google.com");
        //Driver.getDriver().quit();
        Driver.getDriver().close();
    }

    @Test
    public void test2(){
        Driver.getDriver().get("https://www.google.com");
        //Driver.getDriver().quit();
        Driver.getDriver().close();
    }

    @Test
    public void test3(){
        Driver.getDriver().get("https://www.google.com");
        //Driver.getDriver().quit();
        Driver.getDriver().close();
    }
}
