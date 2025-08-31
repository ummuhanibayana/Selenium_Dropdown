package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T7_BackUndForthNavigation {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://google.com");
        WebElement cookies= driver.findElement(By.xpath("(//div[@class='QS5gu sy4vM'])[2]"));
        cookies.click();
        WebElement gmail= driver.findElement(By.xpath("//a[@class='gb_X']"));
        gmail.click();
        String expected1 ="Gmail";
        String actual1 =driver.getTitle();
        if(actual1.contains(expected1)){
            System.out.println("Verification pass");
        }else {
            System.out.println("Verification nicht pass");
        }
        driver.navigate().back();
    }
}
