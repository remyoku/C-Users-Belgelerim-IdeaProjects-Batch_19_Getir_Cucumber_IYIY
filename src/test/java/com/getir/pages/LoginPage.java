package com.getir.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//*[@text='username']")
    public WebElement usernameBox;

    @FindBy(xpath = "//*[@text='password']")
    public WebElement passwordBox;

    @FindBy(xpath = "//*[@text='Submit']")
    public WebElement submitBtn;

    public void login(String username, String password){
        usernameBox.sendKeys(username);
        passwordBox.sendKeys(password);
        submitBtn.click();
    }
}
