package com.myproject.tests.day3_cssSelector_xpath;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class T4_XpathUndCssPractice2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/?locale=de_DE");
        WebElement cookies= driver.findElement(By.xpath("(//span[text()='Optionale Cookies ablehnen'])[1]"));
        cookies.click();
        WebElement emailAdresse= driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy']"));
        emailAdresse.sendKeys("abc@gmail.com" + Keys.ENTER);
        WebElement password= driver.findElement(By.xpath("//input[@type='password']"));
        password.sendKeys("123" + Keys.ENTER);
        List<WebElement> listOfLinks=driver.findElements(By.tagName("a"));
        System.out.println("listOfLinks.size() = " + listOfLinks.size());

        for(WebElement each:listOfLinks){
            System.out.println("each.getText() = " + each.getText());
            System.out.println("each.getAttribute(\"href\") = " + each.getAttribute("href"));
        }

       /* String expected = "Das von dir eingegebene Passwort ist falsch.";
        WebElement actualText= driver.findElement(By.xpath("//div[@class='_9ay7']"));
        if(actualText.getText().equals(expected)){
            System.out.println("pass "+ actualText);
        }else{
            System.out.println("fail "+ expected);
        }

        */


    }
}
