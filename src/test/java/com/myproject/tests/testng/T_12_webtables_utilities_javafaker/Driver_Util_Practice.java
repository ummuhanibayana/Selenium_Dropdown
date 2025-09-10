package com.myproject.tests.testng.T_12_webtables_utilities_javafaker;

import com.myproject.utilities.BrowserUtils;
import com.myproject.utilities.ConfigurationReader;
import com.myproject.utilities.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class Driver_Util_Practice {

    /*
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.getDriver(ConfigurationReader.getProperty("browser"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
     */

    @Test
    public void bing_search_test() {
        Driver.getDriver().get(ConfigurationReader.getProperty("bingURL"));
        WebElement searchBox = Driver.getDriver().findElement(By.xpath("//textarea[@class='sb_form_q']"));
        searchBox.click();
        searchBox.sendKeys(ConfigurationReader.getProperty("bingValue") + Keys.ENTER);

        String expected = ConfigurationReader.getProperty("bingValue") + " - Suchen";

        System.out.println("expected = " + expected);
        BrowserUtils.sleep(2);
        String actual = Driver.getDriver().getTitle();

        System.out.println("actual = " + actual);
        Assert.assertEquals(actual, expected);

    }

    @AfterMethod
    public void tearDown() {
        /*
        Driver.getDriver().quit();
         */
        Driver.closeDriver();
    }
}
