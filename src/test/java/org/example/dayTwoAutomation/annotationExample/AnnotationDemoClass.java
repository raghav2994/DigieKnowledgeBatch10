package org.example.dayTwoAutomation.annotationExample;

import org.testng.annotations.*;

public class AnnotationDemoClass {


    @BeforeSuite
    public void beforeSuite(){
        System.out.println("Before Suite is executed");
    }

    @AfterSuite
    public void afterSuite(){
        System.out.println("After Suite is executed");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("Before Test is executed");
    }

    @AfterTest
    public void afterTest(){
        System.out.println("After Test is executed");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("Before Class is executed");

    }

    @AfterClass
    public void afterClass(){
        System.out.println("After Class is executed");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("Before Method is executed");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("After Method is executed");
    }

    @Test
    public void TestOne(){
        System.out.println("Test one");
    }

    @Test
    public void TestTwo(){
        System.out.println("Test two");
    }

}
