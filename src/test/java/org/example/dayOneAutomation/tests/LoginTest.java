package org.example.dayOneAutomation.tests;

import org.example.dayOneAutomation.base.BaseTest;
import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Verify Customer is able to login with correct userName and PW")
    public void loginSuccessTest() {
        LoginPage loginPage = new LoginPage(driver);
//        loginPage.enterUsername("standard_user");
//        loginPage.clickLogin();
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getPageTitle(), "Products", "Login failed: Products page title mismatch.");
    }

    @Test(description = "Verify error message appears for locked out user.")
    public void loginErrorTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("Sorry, this user has been locked out"),
                "Expected locked out error message was not displayed.");
    }
}