package org.example.dayOneAutomation.digieknowgroupassignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Ankita {

    public static int RajiniMethod(int a, int b) throws InterruptedException {

        int sum = a + b;
        return (sum);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello Everyone");

        RajiniMethod(5,10);
        LoginMethod();

        int a=5, b=10,sum=0;
        sum=add(a,b);
        System.out.println("Addition of a and b is - "+sum);
    }

    public static int add(int a, int b){
        int sum = a + b;
        return sum;
    }

    public static void sajan(){
        System.out.println("Hello, this is Sajan!.");
    }

    public static void LoginMethod() throws InterruptedException {

        ChromeDriver chromedriver = new ChromeDriver();
        chromedriver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);
        chromedriver.
                findElement(By.id("user-name")).
                sendKeys("standard_user");

        chromedriver.
                findElement(By.xpath("//input[@id='password']")).
                sendKeys("secret_sauce");

        chromedriver.
                findElement(By.id("login-button")).
                click();

        Assert.assertTrue(
                chromedriver.findElement(By.xpath("//span[@data-test='title']")).isDisplayed(),
                "Products heading is not displayed");

        chromedriver.quit();

    }


    }




/*


1. GIT PULL -> Put Done on chat window once done
2. Add any new method in any of the classes mentioned under the folder digieknowgroupassignment
 [You cannot choose your own class]
3. Put it on group window that code is ready
4. Once Mentors approve, go ahead commit and push the code and tell me your observation on the chat.


 */
//>>>>>>> 60d0f96c03d1b212ecb0d0430383c3692a82b1c3
