
package com.barorder.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class RegistrationPage {
    private final AndroidDriver driver;

    public RegistrationPage(AndroidDriver driver) {
        this.driver = driver;
    }

    By registerLink = By.id("com.maxapps.barorderhelper:id/registerLink");
    By nameField = By.id("com.maxapps.barorderhelper:id/nameField");
    By emailField = By.id("com.maxapps.barorderhelper:id/emailField");
    By passwordField = By.id("com.maxapps.barorderhelper:id/passwordField");
    By registerButton = By.id("com.maxapps.barorderhelper:id/registerBtn");

    public void register(String name, String email, String password) {
        driver.findElement(registerLink).click();
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(registerButton).click();
    }
}
