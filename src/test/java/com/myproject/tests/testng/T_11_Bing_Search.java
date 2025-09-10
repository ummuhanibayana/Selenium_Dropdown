package com.myproject.tests.testng;

import com.myproject.utilities.ConfigurationReader;
import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;


public class T_11_Bing_Search {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.getDriver(ConfigurationReader.getProperty("browser"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @Test
    public void bing_search_test() {
        driver.get(ConfigurationReader.getProperty("bingURL"));
        WebElement searchBox= driver.findElement(By.xpath("//textarea[@class='sb_form_q']"));
        searchBox.click();
        searchBox.sendKeys(ConfigurationReader.getProperty("bingValue") + Keys.ENTER);

        String expected=ConfigurationReader.getProperty("bingValue") + " - Suchen";
        System.out.println("expected = " + expected);
        String actual= driver.getTitle();
        System.out.println("actual = " + actual);
        Assert.assertTrue(actual.equals(expected));

    }
}
