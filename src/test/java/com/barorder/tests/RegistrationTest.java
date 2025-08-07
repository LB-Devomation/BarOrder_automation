
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.RegistrationPage;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.barorder.utils.TestListener.class)
public class RegistrationTest extends BaseTest {

    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {
        return new Object[][] {
            {"User One", "user1@example.com", "pass1234"},
            {"User Two", "user2@example.com", "pass5678"}
        };
    }

    @Test(dataProvider = "registrationData", groups = {"regression", "registration"})
    @Description("Register multiple users and validate success")
    public void testUserRegistration(String name, String email, String password) {
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.register(name, email, password);

        By confirmation = By.id("com.maxapps.barorderhelper:id/confirmationText"); // adjust if needed
        String text = driver.findElement(confirmation).getText();

        Assert.assertTrue(text.toLowerCase().contains("success"), "Registration should confirm success.");
    }
}
