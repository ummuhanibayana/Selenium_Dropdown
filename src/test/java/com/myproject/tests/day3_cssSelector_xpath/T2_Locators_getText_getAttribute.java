package com.myproject.tests.day3_cssSelector_xpath;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class T2_Locators_getText_getAttribute {
    public static void main(String[] args) {
        WebDriver driver= WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.navigate().to("https://login1.nextbasecrm.com/");
        String expected="Remember me on this computer";
        //
        String actual = driver.findElement(By.className("login-item-checkbox-label")).getText();
        if(actual.equals(expected)){
            System.out.println("Successfully got the correct text.");
        }else{
            System.out.println("Failed to get the correct text.");
        }

        String ExpectedF="Forgot your password?";
        WebElement forgotPasswordLink = driver.findElement(By.className("login-link-forgot-pass"));
        String actualF = forgotPasswordLink.getText();
        if(actualF.equalsIgnoreCase(ExpectedF)){
            System.out.println("Successfully got the correct text for your password .");
        }else{
            System.out.println("Failed to get the correct text for your password .");
        }
        String expectedInHref="forgot_password=yes";
        String actualHrefValue=forgotPasswordLink.getAttribute("href");
        if(actualHrefValue.contains(expectedInHref)){
            System.out.println("HREF attribute value is as EXPECTED.Pass!");
        }else {
            System.out.println("HREF attribute value is not as EXPECTED.Pass!");
        }

        WebElement loginUser= driver.findElement(By.cssSelector("input[class='login-inp']"));
        loginUser.click();
    }
}
