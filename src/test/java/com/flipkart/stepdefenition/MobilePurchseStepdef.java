
package com.flipkart.stepdefenition;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.flipkart.objectrepo.MobilePurchasePage;
import com.flipkart.resources.CommonActions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MobilePurchseStepdef extends CommonActions {

    public static WebDriver driver;

    WebDriverWait wait;
CommonActions c= new CommonActions();  
MobilePurchasePage n=new MobilePurchasePage();

static By closeIcon1=By.xpath("//button[text()='X']");

    @Given("User launch the browser")
    public void user_launch_the_browser() {

        System.setProperty("webdriver.edge.driver",
            "C:\\Users\\pooja\\eclipse-workspace\\cucumbercls\\src\\test\\resources\\msedgedriver.exe");

        driver = new EdgeDriver();
        CommonActions.driver = driver;
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("Browser launched");
    }

    @Given("User login into Flipkart page")
    public void user_login_into_flipkart_page() {

        driver.get("https://www.flipkart.com");

        System.out.println("Flipkart opened");

        try {
            WebElement closeIcon = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                    By.xpath("//button[text()='X']")
            		ExpectedConditions.elementToBeClickable(
                          (By)closeIcon1)
                );

            closeIcon.click();


        } catch(Exception e) {
            System.out.println("Login popup not displayed");
        }
    }

    @When("User Search the mobile")
    public void user_search_the_mobile() {

//        WebElement search = wait.until(
//            ExpectedConditions.visibilityOfElementLocated(By.name("q"))
//        );

//        search.clear();
       c.insertText(n.getSearch(), "Samsung" );

        System.out.println("Searching Samsung");
    }


    @When("User select the mobile with one dimensional list")
    public void user_search_the_mobile_with_one_dim_list(DataTable dataTable) {

        List<String> asList = dataTable.asList();

        for (String mobile : asList) {

            WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q")));

            search.clear();
            search.sendKeys(mobile);
            search.sendKeys(Keys.ENTER);

            System.out.println("Searching mobile: " + mobile);

            wait.until(ExpectedConditions.urlContains("search"));
        }
    }



@When("User select the mobile with one dimensional Map")
public void user_search_the_mobile_with_one_dim_map(DataTable dataTable) {

    Map<String, String> asMap = dataTable.asMap();

    for(Map.Entry<String, String> entry : asMap.entrySet()) {

        driver.switchTo().window(
            driver.getWindowHandles().iterator().next()
        );

        driver.get("https://www.flipkart.com");

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.name("q")
            )
        );

        search.clear();
        search.sendKeys(entry.getValue(), Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search"));

        System.out.println(
            "Searching mobile: " + entry.getValue()
        );
    }
}


    @When("User Searches the mobile {string}")
    public void user_search_the_mobile(String names) {

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("q"))
        );

        search.clear();
        search.sendKeys(names, Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search"));

        System.out.println("Searching mobile: " + names);
    }

    @When("User handle the product window")
    public void user_handle_the_product_window() {

        System.out.println("Handling product window");
c.windowHandling();
        
    }

    @Then("User validate the product")
    public void user_validate_the_mobile_order_price() {

        System.out.println("Product validation");

        System.out.println("Page title: " + driver.getTitle());
    }
}
