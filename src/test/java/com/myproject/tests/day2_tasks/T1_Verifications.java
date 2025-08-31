package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Verifications {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        //driver.get("https://www.amazon.com");//navigate ile ayni fonksionu görür.
        driver.navigate().to("https://www.amazon.com/");
        String expectedUrl = "amazon";
        String actualUrl = driver.getCurrentUrl();
        if (actualUrl.contains(expectedUrl)) {
            System.out.println("Url verifications pass!");
        } else {
            System.out.println("Url verifications failed!");
        }
        String expectedTitle = "Amazon.com";
        System.out.println("expectedTitle = " + expectedTitle);
        String actualTitle = driver.getTitle();
        System.out.println("actualTitle = " + actualTitle);
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verifications pass! " + actualTitle);
        } else {
            System.out.println("Title verifications failed! " + expectedTitle);
        }
        //driver.quit();
    }
}
