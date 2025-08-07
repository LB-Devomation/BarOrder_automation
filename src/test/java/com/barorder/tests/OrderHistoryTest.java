
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.OrderHistoryPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderHistoryTest extends BaseTest {

    @Test
    public void testViewOrderHistory() {
        OrderHistoryPage historyPage = new OrderHistoryPage(driver);
        historyPage.viewHistory();

        By historyList = By.id("com.maxapps.barorderhelper:id/historyList"); // Replace with actual ID
        boolean isDisplayed = driver.findElement(historyList).isDisplayed();

        Assert.assertTrue(isDisplayed, "Order history list should be visible.");
    }
}
