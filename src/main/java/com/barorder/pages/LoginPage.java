
package com.barorder.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage {
    private final AndroidDriver driver;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }

    By emailField = By.id("com.maxapps.barorderhelper:id/emailField");
    By passwordField = By.id("com.maxapps.barorderhelper:id/passwordField");
    By loginButton = By.id("com.maxapps.barorderhelper:id/loginBtn");

    public void login(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}
