package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.pages.DynamicLoadPage;
import com.myproject.utilities.BrowserUtils;
import com.myproject.utilities.Driver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class T_10_ExplicitWaitPractice {
    @Test
    public void test10_wait_until_title_changes() {
        Driver.getDriver().get("https://practice.cydeo.com/dynamic_loading/7");
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        //wait.until(ExpectedConditions.titleIs("Dynamic title"));
        wait.until(ExpectedConditions.titleIs(Driver.getDriver().getTitle()));
        DynamicLoadPage dynamicLoadPage = new DynamicLoadPage();

        Assert.assertTrue(dynamicLoadPage.doneMessage.isDisplayed());
        BrowserUtils.sleep(2);
        Assert.assertTrue(dynamicLoadPage.spongeBobImage.isDisplayed());

        /*
        dynamicLoadPage.doneMessage.isDisplayed();
        dynamicLoadPage.spongeBobImage.isDisplayed();
         */

    }

}
