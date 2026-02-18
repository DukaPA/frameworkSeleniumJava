package com.example.framework.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By usernameInput = By.id("username");
    private By passwordInput = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By successMessage = By.id("flash");
    private By logoutButton = By.cssSelector("a[href='/logout']");

    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public String getErrorMessage() {
        return getText(successMessage);
    }

    public void logout() {
        click(logoutButton);
    }
}
