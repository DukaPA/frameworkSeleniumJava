package com.example.framework.tests;

import com.example.framework.pages.LoginPage;
import com.example.framework.utils.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SecureAreaTest extends BaseTest {

    @Test(groups = { "regression" })
    public void testSecureAreaAccess() {
        // Pre-condition: Login successfully first
        // In a real framework, you might use API calls or cookie injection to bypass UI
        // login for speed
        LoginPage loginPage = new LoginPage();
        DriverManager.getDriver().get("https://the-internet.herokuapp.com/login");
        loginPage.login("tomsmith", "SuperSecretPassword!");

        // Verify we are on the secure area page (simple URL check for this example)
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/secure"), "Not on the secure area page!");
    }
}
