
package com.barorder.tests;

import com.barorder.base.BaseTest;
import com.barorder.pages.LogoutPage;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void testLogout() {
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.logout(); // No assertion here, can be extended
    }
}
