package com.myproject.tests.testng.T_13_upload_actions_jsexecutor;

import com.myproject.pages.LibraryLoginPage;
import com.myproject.utilities.Driver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class T_7_T8_T9_Pom_Practices {
    LibraryLoginPage loginPage;
    @BeforeMethod
    public void setupMethod() {
        Driver.getDriver().get("http://library1.cydeo.com");
        loginPage = new LibraryLoginPage();
    }
    @AfterMethod
    public void tearDownMethod() {
        //Driver.closeDriver();
    }

    @Test
    public void t7_field_required_error_message_test() {
        loginPage.signInButton.click();

        Assert.assertTrue(loginPage.fieldRequiredErrorMessage.isDisplayed());
    }


    @Test
    public void t8_email_format_error_message_test() {


        loginPage.emailButton.sendKeys("username");
        loginPage.signInButton.click();

        Assert.assertTrue(loginPage.emailErrorMessage.isDisplayed());
    }

    @Test
    public void t9_password_or_email_format_error_message_test() {
        loginPage.emailButton.sendKeys("username");

        loginPage.passwordButton.sendKeys("password");
        loginPage.signInButton.click();

        Assert.assertTrue(loginPage.wrongEmailOrPasswordErrorMessage.isDisplayed());

    }
}
