package com.example.framework.tests;

import com.example.framework.pages.LoginPage;
import com.example.framework.utils.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = { "smoke", "regression" })
    public void testLoginSuccess() {
        // Navigate to the demo site
        DriverManager.getDriver().get("https://the-internet.herokuapp.com/login");

        LoginPage loginPage = new LoginPage();
        loginPage.login("tomsmith", "SuperSecretPassword!");

        String successMessage = loginPage.getSuccessMessage();
        Assert.assertTrue(successMessage.contains("You logged into a secure area!"), "Success message mismatch!");

        // Verify Logout
        loginPage.logout();
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/login"), "Logout failed!");
    }

    @Test(groups = { "regression" })
    public void testLoginInvalidUsername() {
        DriverManager.getDriver().get("https://the-internet.herokuapp.com/login");
        LoginPage loginPage = new LoginPage();
        loginPage.login("wronguser", "SuperSecretPassword!");

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Your username is invalid!"),
                "Error message mismatch for invalid username!");
    }

    @Test(groups = { "regression" })
    public void testLoginInvalidPassword() {
        DriverManager.getDriver().get("https://the-internet.herokuapp.com/login");
        LoginPage loginPage = new LoginPage();
        loginPage.login("tomsmith", "wrongpassword");

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Your password is invalid!"),
                "Error message mismatch for invalid password!");
    }

    @Test(groups = { "regression" })
    public void testLoginEmptyCredentials() {
        DriverManager.getDriver().get("https://the-internet.herokuapp.com/login");
        LoginPage loginPage = new LoginPage();
        loginPage.login("", "");

        String errorMessage = loginPage.getErrorMessage();
        // Note: The message might be different or specific to username required
        Assert.assertTrue(errorMessage.contains("Your username is invalid!"),
                "Error message mismatch for empty credentials!");
    }
}
