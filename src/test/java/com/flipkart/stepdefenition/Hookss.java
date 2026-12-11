
package com.flipkart.stepdefenition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hookss {

    public static WebDriver driver;

    @Before
    public void browserLaunch() {

        driver = new EdgeDriver();
        driver.manage().window().maximize();

        System.out.println("Browser launched");
    }

    @After
    public void browserClose() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
