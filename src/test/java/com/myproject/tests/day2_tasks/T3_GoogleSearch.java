package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_GoogleSearch {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://google.com");
        driver.findElement(By.id("L2AGLb")).click();
        WebElement search= driver.findElement(By.id("APjFqb"));
        search.sendKeys("apple" + Keys.ENTER);

        String expectedInBeginningOfTitle= "apple";
        String actualTitle= driver.getTitle();
        if(actualTitle.startsWith(expectedInBeginningOfTitle)){
            System.out.println("Title verification pass!");
        }else{
            System.out.println("Title verification failed");
        }


        //driver.quit();
    }
}
