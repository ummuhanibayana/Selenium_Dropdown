package com.myproject.tests.testng;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class T_5_IFrame {
    WebDriver driver;
    @BeforeTest
    public void setup() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://practice.cydeo.com/iframe");
    }
    @Test
    public void iFrameTest() throws InterruptedException {
        driver.switchTo().frame("mce_0_ifr");
        WebElement paragraphText = driver.findElement(By.xpath("//p[.='Your content goes here.']"));
        Assert.assertTrue(paragraphText.isDisplayed());

        driver.switchTo().parentFrame();
        //driver.switchTo().defaultContent();
        WebElement h3=driver.findElement(By.tagName("h3"));
        System.out.println("h3.getText() = " + h3.getText());
        Assert.assertTrue(h3.isDisplayed());




    }
}
