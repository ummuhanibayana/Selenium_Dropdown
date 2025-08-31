package com.myproject.tests.testng;

import com.myproject.utilities.WebDriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class T_3_Dropdown_Cydeo {
    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        driver = WebDriverFactory.getDriver("chrome");
        driver.get("https://practice.cydeo.com/dropdown");
    }

    @AfterMethod
    public void afterMethod() {
        //driver.close();
    }

    @Test
    public void dropdown_test4() throws InterruptedException {

        Select selectYear = new Select(driver.findElement(By.xpath("//select[@id='year']")));
        Select selectMonth = new Select(driver.findElement(By.xpath("//select[@id='month']")));
        Select dropdrownDay = new Select(driver.findElement(By.xpath("//select[@id='day']")));

        selectYear.selectByVisibleText("1993");
        selectMonth.selectByValue("11");
        dropdrownDay.selectByIndex(0);

        String expectedYear = "1993";
        String expectedMonth = "December";
        String expectedDay = "1";

        String actualYear = selectYear.getFirstSelectedOption().getText();
        String actualMonth = selectMonth.getFirstSelectedOption().getText();
        String actualDay = dropdrownDay.getFirstSelectedOption().getText();

        Assert.assertEquals(expectedYear, actualYear);
        Assert.assertEquals(expectedMonth, actualMonth);
        Assert.assertEquals(expectedDay, actualDay);
    }

    @Test
    public void dropdown_test5() throws InterruptedException {
        Select stateDropdown = new Select(driver.findElement(By.xpath("//select[@id='state']")));
        Thread.sleep(2000);
        stateDropdown.selectByValue("IL");
        Thread.sleep(2000);
        stateDropdown.selectByVisibleText("Virginia");
        Thread.sleep(2000);
        stateDropdown.selectByIndex(5);
        Thread.sleep(2000);

        String expectedOptionText= "California";
        String actualOptionText = stateDropdown.getFirstSelectedOption().getText();
        Assert.assertEquals(expectedOptionText, actualOptionText);
    }

    @Test
    public void dropdown_test6() throws InterruptedException {
        WebElement dropdownLink= driver.findElement(By.xpath("//a[@class='btn btn-secondary dropdown-toggle']"));
        Thread.sleep(2000);
        dropdownLink.click();
        WebElement dropdownFacebook= driver.findElement(By.linkText("Facebook"));
        Thread.sleep(2000);
        dropdownFacebook.click();
        WebElement cookies=driver.findElement(By.xpath("(//span[text()='Alle Cookies erlauben'])[2]"));
        cookies.click();

        System.out.println("driver.getTitle() = " + driver.getTitle());
       String actuelTitle=  driver.getTitle();
        String expextedTitle="Facebook – Anmelden oder Registrieren";
        Assert.assertEquals(actuelTitle,expextedTitle);

    }
}
