package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    private WebDriver driver;

    // Locators
    private final By pageTitle = By.className("title");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page Actions
    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }
}
