
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.HomePage;
import com.barorder.pages.LoginPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.barorder.utils.TestListener.class)
public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
            {"test@example.com", "123456"},
            {"admin@example.com", "adminpass"}
        };
    }

    @Test(dataProvider = "loginData", groups = {"smoke", "login"})
    @Description("Login with multiple credentials and verify home screen is visible")
    public void loginShouldSucceed(String email, String password) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.login(email, password);
        Thread.sleep(2000);

        Assert.assertTrue(homePage.isHomeDisplayed(), "Home screen should appear after login.");
    }
}
