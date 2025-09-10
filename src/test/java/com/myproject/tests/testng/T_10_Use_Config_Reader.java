package com.myproject.tests.testng;

import com.myproject.utilities.BrowserUtils;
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

public class T_10_Use_Config_Reader {

    WebDriver driver;

    @BeforeMethod
    public void setupbeforeMethod() {
        driver = WebDriverFactory.getDriver(ConfigurationReader.getProperty("browser"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(ConfigurationReader.getProperty("googleURL"));

    }

    @Test
    public void google_search_test() {
        WebElement cookiesClick = driver.findElement(By.xpath("//div[.='Alle akzeptieren']"));
        cookiesClick.click();
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys(ConfigurationReader.getProperty("searchValue")+ Keys.ENTER);

        String expected=ConfigurationReader.getProperty("searchValue") + " - Google Suche";
        BrowserUtils.sleep(2);
        String actual= driver.getTitle();
        Assert.assertEquals(actual, expected);

    }
}
