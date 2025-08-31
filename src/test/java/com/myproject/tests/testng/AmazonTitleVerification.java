package com.myproject.tests.testng;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AmazonTitleVerification {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://www.amazon.de/");
    }

    @Test
    public void test3() {
        WebElement titleAmazon = driver.findElement(By.xpath("//title[.='Amazon.de: Günstige Preise für Elektronik & Foto, Filme, Musik, Bücher, Games, Spielzeug & mehr']"));
        String actual = driver.getTitle();
        System.out.println("actual = " + actual);
        String expected = "Amazon.de: Günstige Preise für Elektronik & Foto, Filme, Musik, Bücher, Games, Spielzeug & mehr";
        Assert.assertEquals(actual, expected);


    }
}
