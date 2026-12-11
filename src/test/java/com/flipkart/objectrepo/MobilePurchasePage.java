 package com.flipkart.objectrepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.PageFactory;

import com.flipkart.resources.CommonActions;

public class MobilePurchasePage extends CommonActions{
//hanadle stale element exception
	public MobilePurchasePage() {
		//create above name in step definition
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getSearch() {
		return search;
	}
//generate getter and setter right click source--> generate
	@FindBy (name="q")
	private WebElement search;
	
	@FindBys({
	    @FindBy(name = "Username"),
	    @FindBy(id = "Password")
	})
	private WebElement credential;

	public WebElement getCredential() {
	    return credential;
	}
	@FindAll({
	    @FindBy(name = "Username"),
	    @FindBy(id = "Password")
	})
	private WebElement ORcredential;

	public WebElement getORCredential() {
	    return ORcredential;
	}}
  