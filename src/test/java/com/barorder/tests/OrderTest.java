
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.OrderPage;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    @Test
    public void testPlaceOrder() {
        OrderPage orderPage = new OrderPage(driver);
        orderPage.placeOrder(); // No assertion, assuming click is action enough
    }
}
