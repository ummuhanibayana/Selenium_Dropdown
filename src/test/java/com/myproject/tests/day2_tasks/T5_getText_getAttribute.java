package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T5_getText_getAttribute {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.instagram.com/accounts/login/");
        // Cookies butonuna tıkla
        WebElement cookies = driver.findElement(By.cssSelector("button._a9--._ap36._asz1"));
        cookies.click();
        driver.findElement(By.linkText("Registrieren")).click();

    }
}
