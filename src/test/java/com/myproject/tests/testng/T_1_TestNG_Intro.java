package com.myproject.tests.testng;

import org.testng.Assert;
import org.testng.annotations.*;

public class T_1_TestNG_Intro {
    @BeforeClass
    public void beforeClass(){
        System.out.println("Before Class is running...");
    }
    @AfterClass
    public void afterClass(){
        System.out.println("After Class is running...");
    }
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method is running");
    }
    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method is running");
    }
    @Test(priority = 2)
    public void test1(){
        System.out.println("test 1 is running...");
    }

    @Test(priority = 1)
    public void test2(){
        String expected="apple";
        String actual="apple1";
        System.out.println("test 2 is running...");
        //Assert.assertEquals(actual, expected);
        Assert.assertTrue(actual.equals(expected));
    }
}
