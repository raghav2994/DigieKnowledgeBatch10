package org.example.dayOneAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleTest {

    @Test(description = "Verify Customer is able to login with correct userName and PW")
    public static void loginSuccessTest(){

        // 1. Open a Browser
        ChromeDriver chromeDriver = new ChromeDriver();

        // 2. Hit the url
        chromeDriver.get("https://www.saucedemo.com/");

        // 3. Enter Username
        chromeDriver.
                findElement(By.xpath("//input[@id='user-name']")).
                sendKeys("standard_user");

        // 4. Enter the Password
        chromeDriver.
                findElement(By.xpath("//input[@placeholder='Password']")).
                sendKeys("secret_sauce");

        // 5. Click on Login Button
        chromeDriver.
                findElement(By.id("login-button")).
                click();

        // 6. Verify if customer is able to login
               // Add a assertion


        chromeDriver.quit();
    }

    @Test
    public static void loginErrorTest(){
        ChromeDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://www.saucedemo.com/");
        chromeDriver.
                findElement(By.xpath("//input[@id='user-name']")).
                sendKeys("error_user");
        chromeDriver.
                findElement(By.xpath("//input[@placeholder='Password']")).
                sendKeys("secret_sauce");
        chromeDriver.
                findElement(By.id("login-button")).
                click();
        chromeDriver.quit();
    }

}
