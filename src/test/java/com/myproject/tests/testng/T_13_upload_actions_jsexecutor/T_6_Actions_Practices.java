package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.utilities.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class T_6_Actions_Practices {

    @BeforeMethod
    public void setup() {
        Driver.getDriver().get("https://practice.cydeo.com/drag_and_drop_circles");
    }

    @AfterMethod
    public void teardown() {
        Driver.closeDriver();
    }

    @Test
    public void test2_default_value_verification() {
        WebElement bigCircle = Driver.getDriver().findElement(By.id("droptarget"));

        //Drag the small circle here.

        String expected= "Drag the small circle here.";
        System.out.println("expected = " + expected);

        String actual = bigCircle.getText();
        System.out.println("actual   = " + actual);

        assertEquals(actual, expected);

    }

    @Test
    public void test3_drop_into_the_big_circle() {
        WebElement bigCircle = Driver.getDriver().findElement(By.id("droptarget"));
        WebElement smallCircle = Driver.getDriver().findElement(By.id("draggable"));

        //Drag the small circle here.

        Actions actions = new Actions(Driver.getDriver());
        //actions.dragAndDrop(smallCircle, bigCircle).perform();

        actions.clickAndHold(smallCircle)
                .pause(2000)
                .moveToElement(bigCircle)
                .pause(2000)
                .release()
                .perform();

        //div[text()='You did great!']

        String expected = "You did great!";
        System.out.println("expected = " + expected);
        String actual= bigCircle.getText();
        System.out.println("actual   = " + actual);
        assertEquals(actual, expected);

    }

    @Test
    public void test4_click_and_holl_small_circle() {
        WebElement bigCircle = Driver.getDriver().findElement(By.id("droptarget"));
        WebElement smallCircle = Driver.getDriver().findElement(By.id("draggable"));
        WebElement cydeoLink=Driver.getDriver().findElement(By.linkText("CYDEO"));

        //Drag the small circle here.

        Actions actions = new Actions(Driver.getDriver());
        //actions.dragAndDrop(bigCircle, smallCircle).perform();

        actions.clickAndHold(smallCircle)
                .pause(2000)
                .moveToElement(cydeoLink)
                .pause(2000)
                //.release()
                .perform();

        //div[text()='You did great!']

        String expected = "Drop here.";  //Try again!
        // String expected = "Try again!";  //Drop here.
        System.out.println("expected = " + expected);
        String actual= bigCircle.getText();
        System.out.println("actual   = " + actual);
        assertEquals(actual, expected);

    }

    @Test
    public void test5_click_and_holl_small_circle() {
        WebElement bigCircle = Driver.getDriver().findElement(By.id("droptarget"));
        WebElement smallCircle = Driver.getDriver().findElement(By.id("draggable"));
        WebElement cydeoLink=Driver.getDriver().findElement(By.linkText("CYDEO"));

        //Drag the small circle here.

        Actions actions = new Actions(Driver.getDriver());
        //actions.dragAndDrop(bigCircle, smallCircle).perform();

        actions.clickAndHold(smallCircle)
                .pause(2000)
                .moveToElement(cydeoLink)
                .pause(2000)
                .perform();

        //div[text()='You did great!']

        String expected = "Drop here.";
        System.out.println("expected = " + expected);
        String actual= bigCircle.getText();
        System.out.println("actual   = " + actual);
        assertEquals(actual, expected);

    }

    @Test
    public void test6_outside_small_circle() {
        WebElement bigCircle = Driver.getDriver().findElement(By.id("droptarget"));
        WebElement smallCircle = Driver.getDriver().findElement(By.id("draggable"));
        WebElement cydeoLink=Driver.getDriver().findElement(By.linkText("CYDEO"));

        //Drag the small circle here.

        Actions actions = new Actions(Driver.getDriver());
        //actions.dragAndDrop(bigCircle, smallCircle).perform();

        actions.clickAndHold(smallCircle)
                .pause(2000)
                .moveToElement(cydeoLink)
                .pause(2000)
                .release()
                .perform();

        //div[text()='You did great!']

        String expected = "Try again!";
        System.out.println("expected = " + expected);
        String actual= bigCircle.getText();
        System.out.println("actual   = " + actual);
        assertEquals(actual, expected);

    }

    @Test
    public void test7_drop_into_the_big_circle() {
        WebElement bigCircle = Driver.getDriver().findElement(By.id("droptarget"));
        WebElement smallCircle = Driver.getDriver().findElement(By.id("draggable"));

        //Drag the small circle here.

        Actions actions = new Actions(Driver.getDriver());
        //actions.dragAndDrop(smallCircle, bigCircle).perform();

        actions.clickAndHold(smallCircle)
                .pause(2000)
                .moveToElement(bigCircle)
                .pause(2000)
                .perform();

        //div[text()='You did great!']

        String expected = "Now drop...";
        System.out.println("expected = " + expected);
        String actual= bigCircle.getText();
        System.out.println("actual   = " + actual);
        assertEquals(actual, expected);

    }
}
