
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.LoginPage;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.barorder.utils.TestListener.class)
public class InvalidLoginTest extends BaseTest {

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
            {"fake@example.com", "wrong"},
            {"", "somepass"},
            {"user@example.com", ""}
        };
    }

    @Test(dataProvider = "invalidLoginData", groups = {"negative", "login"})
    @Description("Attempt login with invalid credentials and verify failure")
    public void loginShouldFailWithInvalidCredentials(String email, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        By errorMessage = By.id("com.maxapps.barorderhelper:id/errorText"); // adjust as needed
        String errorText = driver.findElement(errorMessage).getText();

        Assert.assertTrue(errorText.toLowerCase().contains("invalid"), "Error message should indicate invalid credentials.");
    }
}
