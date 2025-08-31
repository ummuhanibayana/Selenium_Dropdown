package com.myproject.tests.day2_tasks;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class T8_Locators_getText {
    public static void main(String[] args) {
        //WebDriverManager.chromedriver().setup();
        //WebDriver driver = new ChromeDriver();
        WebDriver driver= WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.navigate().to("https://login1.nextbasecrm.com/");
        WebElement inputUsername= driver.findElement(By.name("USER_LOGIN"));
        inputUsername.sendKeys("abc");
        WebElement inputPasswort= driver.findElement(By.name("USER_PASSWORD"));
        inputPasswort.sendKeys("123");
        WebElement inputLogin= driver.findElement(By.className("login-btn"));
        inputLogin.click();

        String expected="Incorrect login or password";
        String actual=driver.findElement(By.className("errortext")).getText();
        if(actual.equals(expected)){
            System.out.println("Login Successfull");
        }else {
            System.out.println("Login Failed");
        }

    }
}
