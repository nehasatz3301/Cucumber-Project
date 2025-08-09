package com.adac.locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class BookAHotel extends SelectLocator {
	public BookAHotel() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='first_name']")
	private WebElement firstname;
	@FindBy(xpath="//input[@id='last_name']")
	private WebElement lastname;
	@FindBy(xpath="//textarea[@id='address']")
	private WebElement address;
	@FindBy(xpath="//input[@name ='cc_num']")
	private WebElement cardnum;
	@FindBy(xpath="//select[@name='cc_type']")
	private WebElement cardtype;
	@FindBy(xpath="//select[@id='cc_exp_month']")
	private WebElement Expmonth;
	@FindBy(xpath="//select[@name='cc_exp_year']")
	private WebElement Expyear;
	@FindBy(xpath="//input[@id='cc_cvv']")
	private WebElement CVVno;
	@FindBy(xpath="//input[@id='book_now']")
	private WebElement Book;
	@FindBy(xpath="//input[@name='order_no']")
	private WebElement orderNo;
	
	
	
	public WebElement firstname() {
		return firstname;
	}

	public WebElement lastname() {
		return lastname;
	}
	
	public WebElement address() {
		return address;
	}

	public WebElement cardnum() {
		return cardnum;
	}
	
	public WebElement cardtype() {
		return cardtype;
	}

	public WebElement Expmonth() {
		return Expmonth;
	}
	
	public WebElement Expyear() {
		return Expyear;
	}
	
	public WebElement CVVno() {
		return CVVno;
	}
	
	public WebElement Book() {
		return Book;
	}
	
	public WebElement orderNo() {
		return orderNo;
	}
}
