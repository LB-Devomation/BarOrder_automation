
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test
    public void homeShouldBeAccessible() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomeDisplayed(), "Home screen should be visible.");
    }
}
