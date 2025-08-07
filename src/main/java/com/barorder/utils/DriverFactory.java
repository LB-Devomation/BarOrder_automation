
package com.barorder.utils;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {
    private static AndroidDriver<MobileElement> driver;

    public static AndroidDriver<MobileElement> getDriver() {
        if (driver == null) {
            try {
                DesiredCapabilities caps = new DesiredCapabilities();
                caps.setCapability("platformName", "Android");
                caps.setCapability("automationName", "UiAutomator2");
                caps.setCapability("deviceName", "emulator-5554");
                caps.setCapability("app", System.getProperty("user.dir") + "/app/app-release.apk");
                caps.setCapability("appPackage", "com.maxapps.barorderhelper");
                caps.setCapability("appActivity", "com.maxapps.barorderhelper.MainActivity");
                caps.setCapability("autoGrantPermissions", true);
                driver = new AndroidDriver<>(new URL("http://127.0.0.1:4723/wd/hub"), caps);
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
