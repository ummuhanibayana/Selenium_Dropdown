package com.myproject.tests.testng;

import com.myproject.utilities.BrowserUtils;
import com.myproject.utilities.CRM_Utilities;
import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class T_7_CRM_Login_Test {
    WebDriver driver;
    @BeforeMethod
    public void setup(){
        driver= WebDriverFactory.getDriver("chrome");
        driver.get("https://login1.nextbasecrm.com");
    }
    @Test
    public void loginTest(){
        CRM_Utilities.login_crm(driver, "helpdesk1@cydeo.com", "UserUser");
        BrowserUtils.verifyTitle(driver, "Portal");

    }
}
