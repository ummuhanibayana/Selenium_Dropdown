package com.myproject.tests.day3_cssSelector_xpath;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class T3_CydeoXpathUndCssPractice {
    public static void main(String[] args) {
        WebDriver driver = WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.get("https://practice.cydeo.com/forgot_password");
        WebElement home = driver.findElement(By.cssSelector("a.nav-link"));
        System.out.println("home.getText() = " + home.getText());
        WebElement home1 = driver.findElement(By.cssSelector("a[href='/"));
        System.out.println("home1.getText() = " + home1.getText());
        home1.click();

        WebElement header_ex = driver.findElement(By.cssSelector("div[class='example'] > h2"));
        System.out.println("header_ex.getText() = " + header_ex.getText());
        WebElement header_ex2 = driver.findElement(By.cssSelector("div.example > h2"));
        System.out.println("header_ex2.getText() = " + header_ex2.getText());

        WebElement email = driver.findElement(By.xpath("//label[@for='email']"));
        System.out.println("email.getText() = " + email.getText());
        WebElement email1 = driver.findElement(By.xpath("//label[.='E-mail']"));
        System.out.println("email1.getText() = " + email1.getText());
        WebElement emailinputEx1 = driver.findElement(By.xpath("//input[@name='email']"));
        WebElement emailinputEx2 = driver.findElement(By.xpath("//input[contains(@pattern='a-z']"));

        WebElement emailinputEx3 = driver.findElement(By.xpath("//button[@id='form_submit']"));

        WebElement poweredByCydeoText = driver.findElement(By.xpath("//div[@style=\"text-align: center;\"]"));
        System.out.println("poweredByCydeoText.isDisplayed() = " + poweredByCydeoText.isDisplayed());
       /* WebElement powClick= driver.findElement(By.xpath("//a[@href='https://cydeo.com/']"));
        powClick.click();
        WebElement powClick1= driver.findElement(By.cssSelector("a[href='https://cydeo.com/']"));
        powClick1.click();
        */
    }
}
