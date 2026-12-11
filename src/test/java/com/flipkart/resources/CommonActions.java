package com.flipkart.resources;

import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CommonActions {

    public static WebDriver driver;

    public void windowHandling() {

        String currentWindow = driver.getWindowHandle();

        System.out.println("Current window: " + currentWindow);

        Set<String> allWindows = driver.getWindowHandles();

        System.out.println("Total windows: " + allWindows.size());

        for (String window : allWindows) {

            driver.switchTo().window(window);

            System.out.println("Page title: " + driver.getTitle());
        }
    }


public void insertText(WebElement ele, String value) {
	 ele.sendKeys(value, Keys.ENTER);
}
}