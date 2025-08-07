
package com.barorder.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OrderHistoryPage {
    private final AndroidDriver driver;

    public OrderHistoryPage(AndroidDriver driver) {
        this.driver = driver;
    }

    By historyButton = By.id("com.maxapps.barorderhelper:id/historyBtn");

    public void viewHistory() {
        driver.findElement(historyButton).click();
    }
}
