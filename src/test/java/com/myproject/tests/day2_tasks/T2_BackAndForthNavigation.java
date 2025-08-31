package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_BackAndForthNavigation {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.cydeo.com");
        driver.findElement(By.linkText ("A/B Testing")).click();
        Thread.sleep(2000);
        String expectedTitle="No A/B Test";
        String actualTitle=driver.getTitle();
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verifications succeed! " + expectedTitle);
        }else  {
            System.out.println("Title verifications failed! " + expectedTitle);
        }
         driver.navigate().back();
        expectedTitle="Practice";
        actualTitle=driver.getTitle();
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verifications success! " + expectedTitle);
        }else {
            System.out.println("Title verifications failed! " + actualTitle);
        }
        driver.quit();

    }
}
