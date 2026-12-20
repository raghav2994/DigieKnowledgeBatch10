package org.example.dayOneAutomation.digieknowgroupassignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class VigneshwaranBaskaran {

    public static void main(String[] args) {
        System.out.println("This is from Vignesh's commit");
        System.out.println("New method added in the file by Dilpreet... openGoogleHomePage() ");
        Dilpreet();
    }

    public static void Dilpreet(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dilpr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com");
        String expectedTitle = "Google";
        System.out.println("Actual title is: " + driver.getTitle());
        Assert.assertEquals(driver.getTitle(), expectedTitle);

        driver.quit();
    }
}
