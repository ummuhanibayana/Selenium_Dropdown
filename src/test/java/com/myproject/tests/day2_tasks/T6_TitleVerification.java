package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T6_TitleVerification {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.etsy.com");           
        WebElement cookies = driver.findElement(By.xpath("(//button[@data-clg-id='WtButton'])[3]"));
        cookies.click();
        WebElement woodSpoon = driver.findElement(By.xpath("//input[@id='global-enhancements-search-query']"));
        woodSpoon.sendKeys("woodspoon" + Keys.ENTER);

        WebElement cookieswood = driver.findElement(By.xpath("(//button[@class='wt-btn wt-btn--filled wt-mb-xs-0'])[2]"));
        cookieswood.click();
    }
}
