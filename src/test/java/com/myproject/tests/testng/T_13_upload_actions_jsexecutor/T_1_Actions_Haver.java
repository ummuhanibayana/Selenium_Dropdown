package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.utilities.Driver;
import com.myproject.utilities.BrowserUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class T_1_Actions_Haver {
    @Test
    public void havering_test(){
        Driver.getDriver().get("https://practice.cydeo.com/hovers");
        WebElement image1= Driver.getDriver().findElement(By.xpath("(//img)[1]"));
        WebElement image2= Driver.getDriver().findElement(By.xpath("(//img)[2]"));
        WebElement image3= Driver.getDriver().findElement(By.xpath("(//img)[3]"));

        WebElement user1=Driver.getDriver().findElement(By.xpath("//h5[text()='name: user1']"));
        WebElement user2=Driver.getDriver().findElement(By.xpath("//h5[text()='name: user2']"));
        WebElement user3=Driver.getDriver().findElement(By.xpath("//h5[text()='name: user3']"));

        Actions actions=new Actions(Driver.getDriver());
        BrowserUtils.sleep(2);
        actions.moveToElement(image1).perform();

        Assert.assertTrue(user1.isDisplayed());

        BrowserUtils.sleep(2);
        actions.moveToElement(image2).perform();

        Assert.assertTrue(user2.isDisplayed());

        BrowserUtils.sleep(2);
        actions.moveToElement(image3).perform();

        Assert.assertTrue(user3.isDisplayed());

        Driver.closeDriver();
    }
}
