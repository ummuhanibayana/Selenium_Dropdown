package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.utilities.Driver;
import com.myproject.utilities.BrowserUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class T_5_JSExecutor_Scroll {


    @Test
    public void Jscroll_using_js_executort(){
        Driver.getDriver().get("https://practice.cydeo.com/large");
        WebElement cydeoLink= Driver.getDriver().findElement(By.linkText("CYDEO"));
        WebElement homeLink= Driver.getDriver().findElement(By.linkText("Home"));

        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();

        BrowserUtils.sleep(2);
        js.executeScript("arguments[0].scrollIntoView(true);", cydeoLink, homeLink);

        BrowserUtils.sleep(2);
        js.executeScript("arguments[1].scrollIntoView(true);", cydeoLink, homeLink);
    }
}
