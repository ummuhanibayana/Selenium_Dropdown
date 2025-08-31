package com.myproject.tests.day3_cssSelector_xpath;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class T4_Cydeo_checkboxes_radiobuttons {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://www.amazon.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        clickAndVerifyRadioButton(driver, "//input[@class='a-button-input']","ABC");
    }

    private static void clickAndVerifyRadioButton(WebDriver driver, String nameAttribute, String expectedID) {
        List<WebElement> checkboxes = driver.findElements(By.name(nameAttribute));
        for (WebElement each : checkboxes) {
            String actualID = each.getAttribute("id");
            System.out.println("actualID = " + actualID);
            if (actualID.equals(expectedID)) {
                each.click();
                System.out.println("actualID '" + actualID + "' is Selected: " + each.isSelected());
                break;
            }
        }
    }
}

