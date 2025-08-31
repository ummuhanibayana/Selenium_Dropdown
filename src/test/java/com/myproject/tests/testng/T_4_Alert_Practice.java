package com.myproject.tests.testng;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class T_4_Alert_Practice {
    WebDriver driver;
    @BeforeTest
    public void setup() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://practice.cydeo.com/javascript_alerts");
    }
    @Test
    public void test_Alert() {
        WebElement clickAlert= driver.findElement(By.xpath("//button[.='Click for JS Alert']"));
        clickAlert.click();
        Alert alert = driver.switchTo().alert();
        alert.accept();

        WebElement resultText= driver.findElement(By.xpath("//p[text()='You successfully clicked an alert']"));
        System.out.println("resultText.isDisplayed() = " + resultText.isDisplayed());

        //if assertions failed
        Assert.assertTrue(resultText.isDisplayed(), "Result text is not displayed");

        String expected= "You successfully clicked an alert";
        String actual= resultText.getText();
        Assert.assertEquals(actual, expected, "actual text is not as expected");
    }

}
