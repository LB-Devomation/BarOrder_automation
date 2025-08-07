
package com.barorder.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OrderPage {
    private final AndroidDriver driver;

    public OrderPage(AndroidDriver driver) {
        this.driver = driver;
    }

    By orderButton = By.id("com.maxapps.barorderhelper:id/orderBtn");

    public void placeOrder() {
        driver.findElement(orderButton).click();
    }
}
