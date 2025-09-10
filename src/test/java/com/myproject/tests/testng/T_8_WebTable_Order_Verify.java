package com.myproject.tests.testng;

import com.myproject.utilities.WebDriverFactory;
import com.myproject.utilities.WebOrderUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class T_8_WebTable_Order_Verify {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://practice.cydeo.com/web-tables");
    }

    @Test
    public void order_verify_name_test() {
        WebElement bobsName = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']"));
        System.out.println("bobsName.getText() = " + bobsName.getText());

        String expectedText = "Bob Martin";
        String actualText = bobsName.getText();
        Assert.assertEquals(actualText, expectedText, "Names are not matching!");

        //WebElement bobOrderDate = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']/../td[5]"));
        WebElement bobOrderDate = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']/following-sibling::td[3]"));
        System.out.println("bobOrderDate.getText() = " + bobOrderDate.getText());

        String expected="12/31/2021";
        String actual = bobOrderDate.getText();
        Assert.assertEquals(actual, expected, "Date are not matching!");

    }
    @Test
    public void order_verify_customer_name_test() {
    WebOrderUtils.returnOrderDate(driver, "Bob Martin");
    }
    @Test
    public void order_verify_customer_date_test() {
        WebOrderUtils.dateVerify(driver,"John Doe", "01/08/2021");
    }

}
