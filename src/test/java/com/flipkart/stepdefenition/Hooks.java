
package com.flipkart.stepdefenition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    public static WebDriver driver;
    public static WebDriverWait wait;

    @Before
    public void browserLaunch() {

        System.setProperty(
            "webdriver.edge.driver",
            "C:\\Users\\pooja\\eclipse-workspace\\cucumbercls\\src\\test\\resources\\msedgedriver.exe"
        );

        driver = new EdgeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("Before - Browser launched");
    }

    @After
    public void browserQuit() {

        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
        }

        System.out.println("After - Browser closed");
    }
}
