package com.myproject.tests.testng;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class T_2_Dropdown_Intro {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://www.amazon.de/");
    }
    @Test
    public void test(){                                            
        WebElement simpleDropdown= driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
        Select select = new Select(simpleDropdown);
        String expectedDropdown= "Alle Kategorien";
        String actualDropdown= select.getFirstSelectedOption().getText();
        Assert.assertEquals(actualDropdown, expectedDropdown);
        Assert.assertTrue(actualDropdown.equals(expectedDropdown));
    }
}
