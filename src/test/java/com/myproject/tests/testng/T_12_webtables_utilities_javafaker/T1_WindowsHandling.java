package com.myproject.tests.testng.T_12_webtables_utilities_javafaker;

import com.myproject.utilities.BrowserUtils;
import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Set;

public class T1_WindowsHandling {
    WebDriver driver;
    @BeforeMethod
    public void setupMethod() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://www.amazon.com");
    }
    @Test
    public void window_handling_test(){
        ((JavascriptExecutor)driver).executeScript("window.open('https://etsy.com', '_blank');");
        ((JavascriptExecutor)driver).executeScript("window.open('https://google.com', '_blank');");
        ((JavascriptExecutor)driver).executeScript("window.open('https://facebook.com', '_blank');");

        Set<String> allWindowHandles = driver.getWindowHandles();
        
        for(String each :allWindowHandles) {
            driver.switchTo().window(each);
            System.out.println("Current URL: " + driver.getCurrentUrl());

            if(driver.getCurrentUrl().contains("etsy")){
                break;
            }
        }
        /* String actualTitle= driver.getTitle();
        String expectedTitle = "Etsy";
        Assert.assertTrue(actualTitle.contains(expectedTitle));
         */

        BrowserUtils.verifyTitle(driver,"Etsy");
    }

    @Test
    public void window_handling_test2(){
        ((JavascriptExecutor)driver).executeScript("window.open('https://etsy.com', '_blank');");
        ((JavascriptExecutor)driver).executeScript("window.open('https://google.com', '_blank');");
        ((JavascriptExecutor)driver).executeScript("window.open('https://facebook.com', '_blank');");

        BrowserUtils.switchWindowAndVerify(driver,"etsy","Etsy");

    }


    @AfterMethod
    public void tearDownMethod(){
        driver.quit();
    }
}
