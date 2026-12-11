
package com.flipkart.stepdefenition;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

public class insurance {

    WebDriver driver;
    WebDriverWait wait;

    By username = By.id("user-name");
    By password = By.id("password");
    By loginButton = By.id("login-button");
    By dashboard = By.id("inventory_container");
    By errorMessage = By.cssSelector("[data-test='error']");

    // 2 seconds pause
    public void pause() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Given("user is on the insurance login page")
    public void user_is_on_login_page() {

        driver = Hookss.driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.get("https://www.saucedemo.com/");

        wait.until(webDriver ->
            ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState")
            .equals("complete"));

        pause();
    }

    @When("user enters username {string}")
    public void user_enters_username(String user) {

        WebElement usernameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(username));

        usernameField.clear();
        pause();

        usernameField.sendKeys(user);
        pause();
    }

    @When("user enters password {string}")
    public void user_enters_password(String pass) {

        WebElement passwordField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(password));

        passwordField.clear();
        pause();

        passwordField.sendKeys(pass);
        pause();
    }

    @When("user clicks the Login button")
    public void user_clicks_login_button() {

        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)).click();

        pause();
    }

    @Then("user should see the Dashboard")
    public void user_should_see_dashboard() {

        boolean result = wait.until(
            ExpectedConditions.visibilityOfElementLocated(dashboard))
            .isDisplayed();

        Assert.assertTrue("Dashboard is not displayed", result);
        pause();
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {

        boolean result = wait.until(
            ExpectedConditions.visibilityOfElementLocated(errorMessage))
            .isDisplayed();

        Assert.assertTrue("Error message is not displayed", result);
        pause();
    }

    @Then("login result should be displayed")
    public void login_result_should_be_displayed() {

        boolean result = wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOfElementLocated(dashboard),
            ExpectedConditions.visibilityOfElementLocated(errorMessage)
        )) != null;

        Assert.assertTrue("Login result not displayed", result);
        pause();
    }

    @When("user enters the following details")
    public void user_enters_the_following_details(DataTable dataTable) {

        Map<String, String> details =
            dataTable.asMap(String.class, String.class);

        WebElement usernameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(username));

        usernameField.sendKeys(details.get("Username"));
        pause();

        WebElement passwordField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(password));

        passwordField.sendKeys(details.get("Password"));
        pause();
    }
}
