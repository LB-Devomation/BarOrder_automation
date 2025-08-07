
package com.barorder.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage {
    private final AndroidDriver driver;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    By title = By.id("com.maxapps.barorderhelper:id/title");

    public boolean isHomeDisplayed() {
        return driver.findElement(title).isDisplayed();
    }
}
