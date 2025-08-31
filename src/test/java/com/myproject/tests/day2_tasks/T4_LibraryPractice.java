package com.myproject.tests.day2_tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T4_LibraryPractice {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.instagram.com/accounts/login/");

        // Cookies butonuna tıkla
        WebElement cookies = driver.findElement(By.cssSelector("button._a9--._ap36._asz1"));
        cookies.click();

        // Username input
        WebElement email = driver.findElement(By.name("username"));
        email.sendKeys("user@gmail.com");

        // Password input
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("abc123");

        // Login butonu
        WebElement submit = driver.findElement(By.cssSelector("button[type='submit']"));
        submit.click();
        driver.findElement(By.linkText("Registrieren")).click();

    }

}
