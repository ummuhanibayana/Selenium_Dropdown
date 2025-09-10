package com.myproject.pages;

import com.myproject.utilities.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LibraryLoginPage {

    public LibraryLoginPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "//button[.='Sign in']")
    public WebElement signInButton;

    @FindBy(xpath = "//div[.='This field is required.']")
    public WebElement fieldRequiredErrorMessage;

    @FindBy(xpath = "//input[@id='inputEmail']")
    public WebElement emailButton;

    @FindBy(xpath = "(//div[.='Please enter a valid email address.'])[1]")
    public WebElement emailErrorMessage;

    @FindBy(xpath = "//input[@id='inputPassword']")
    public WebElement passwordButton;

    @FindBy(xpath = "//div[@class='alert alert-danger']")
    public WebElement wrongEmailOrPasswordErrorMessage;

}
