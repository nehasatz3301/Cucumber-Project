package com.adac.locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class SelectLocator extends SearchLocators{
	public SelectLocator() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@type='radio']")
	private WebElement radio;
	@FindBy(xpath="//input[@id='continue']")
	private WebElement proceed;
	

	public WebElement getradio() {
		return radio;
	}

	public WebElement getcontinue() {
		return proceed;
	}
} 