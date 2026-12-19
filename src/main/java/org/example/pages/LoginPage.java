package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    private WebDriver d2;

    // 1. Locators
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    // 2. Constructor
    public LoginPage(WebDriver driver) {
        this.d2 = driver;
    }

    // 3. Page Actions
    public void enterUsername(String username) {
        d2.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        d2.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        d2.findElement(loginButton).click();
    }

    // Combined helper action
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return d2.findElement(errorMessage).getText();
    }
}