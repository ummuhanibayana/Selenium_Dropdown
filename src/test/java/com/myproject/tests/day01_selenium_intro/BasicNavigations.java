package com.myproject.tests.day01_selenium_intro;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicNavigations {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://mvnrepository.com/");
        //System.out.println("driver.getTitle() = " + driver.getTitle());
        String currentTitle=driver.getTitle();
        System.out.println("currentTitle = " + currentTitle);
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        driver.navigate().forward();
        Thread.sleep(3000);
        driver.navigate().refresh();
        driver.get("https://google.com/");
        // System.out.println("driver.getTitle() = " + driver.getTitle());
        currentTitle=driver.getTitle();
        System.out.println("currentTitle = " + currentTitle);

    }
}
