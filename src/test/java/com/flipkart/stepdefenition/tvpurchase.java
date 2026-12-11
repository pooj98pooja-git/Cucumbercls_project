package com.flipkart.stepdefenition;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.When;

public class tvpurchase {
	@When("User Search the TV")
	public void user_search_the_tv() {
		WebElement search = MobilePurchseStepdef.driver.findElement(By.name("q"));

        search.sendKeys("Samsung", Keys.ENTER);

        System.out.println("search");

        WebElement prod = MobilePurchseStepdef.driver.findElement(
            By.xpath("(//div[contains(text(),'Samsung')])[1]")
        );

        prod.click();
	}

}
