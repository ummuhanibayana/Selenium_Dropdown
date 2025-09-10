package com.myproject.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class WebOrderUtils {
    public static String returnOrderDate(WebDriver driver, String customerName) {

        String locator = "//td[.='" + customerName + "']/following-sibling::td[3]";
        WebElement customerDateCell = driver.findElement(By.xpath(locator));
        System.out.println("customerDateCell.getText() = " + customerDateCell.getText());
        return customerDateCell.getText();

        //WebElement bobOrderDate = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']/../td[5]"));
        //WebElement bobsName = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']"));
        //WebElement bobOrderDate = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']/following-sibling::td[3]"));

    }
    public static void dateVerify(WebDriver driver, String customerName, String expectedOrderDate) {

        String locator = "//td[.='" + customerName + "']/following-sibling::td[3]";
        WebElement customerDateCell = driver.findElement(By.xpath(locator));

        String actualOrderDate = customerDateCell.getText();
        System.out.println("actualOrderDate = " + actualOrderDate);

        Assert.assertEquals(actualOrderDate, expectedOrderDate);

        //WebElement bobOrderDate = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']/../td[5]"));
        //WebElement bobsName = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']"));
        //WebElement bobOrderDate = driver.findElement(By.xpath("// table[@class='SampleTable']//td[.='Bob Martin']/following-sibling::td[3]"));
    }
}
