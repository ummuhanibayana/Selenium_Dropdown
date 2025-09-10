package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.utilities.Driver;
import com.myproject.utilities.BrowserUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class T_2_Scrolling_Practice {

    @Test
    public void scrolling_practices(){
        Driver.getDriver().get("http://practice.cydeo.com");

        WebElement fileDownloadText= Driver.getDriver().findElement(By.xpath("//a[text()='Radio Buttons']"));

        Actions actions = new Actions(Driver.getDriver());
        actions.moveToElement(fileDownloadText).perform();


        BrowserUtils.sleep(2);
        actions.sendKeys(Keys.PAGE_UP).perform();
    }
}
