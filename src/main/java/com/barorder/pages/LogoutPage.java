
package com.barorder.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LogoutPage {
    private final AndroidDriver driver;

    public LogoutPage(AndroidDriver driver) {
        this.driver = driver;
    }

    By logoutButton = By.id("com.maxapps.barorderhelper:id/logoutBtn");

    public void logout() {
        driver.findElement(logoutButton).click();
    }
}
