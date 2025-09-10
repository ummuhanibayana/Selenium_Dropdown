package com.myproject.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CRM_Utilities {
    public static void login_crm(WebDriver driver, String username, String password){
        WebElement userButton= driver.findElement(By.xpath("(//input[@class='login-inp'])[1]"));
        userButton.sendKeys(username);

        WebElement passwordButton= driver.findElement(By.xpath("(//input[@class='login-inp'])[2]"));
        passwordButton.sendKeys(password);

        WebElement loginClick= driver.findElement(By.xpath("//input[@value='Log In']"));
        loginClick.click();
    }
}
