package com.adac.pageExecution;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.adac.locators.BookAHotel;

import BaseClass.BaseClass;



public class BookAhotelExecution extends SelectLocatorExecution{
	
	public static void firstName(String firstName) {
        BaseClass.sendkeys(new BookAHotel().firstname(), firstName);
    }

    public static void lastName(String lastName) {
        BaseClass.sendkeys(new BookAHotel().lastname(), lastName);
    }

    public static void addressBook(String address) {
        BaseClass.sendkeys(new BookAHotel().address(), address);
    }

    public static void cardNumber(String cardNum) {
        BaseClass.sendkeys(new BookAHotel().cardnum(), cardNum);
    }

    public static void cardType(String cardType) {
        BaseClass.dropDown1(new BookAHotel().cardtype(), cardType);
    }

    public static void expMonth(String expMonth) {
        BaseClass.dropDown1(new BookAHotel().Expmonth(), expMonth);
    }

    public static void expYear(String expYear) {
        BaseClass.dropDown1(new BookAHotel().Expyear(), expYear);
    }

    public static void CVVnumber(String cvv) {
        BaseClass.sendkeys(new BookAHotel().CVVno(), cvv);
    }

    public static void BookHotel() {
        BaseClass.click(new BookAHotel().Book());
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement bookHotel = wait.until(ExpectedConditions.visibilityOf(new BookAHotel().Book())); 
    }

    public static void orderNumber() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement orderNum = wait.until(ExpectedConditions.visibilityOf(new BookAHotel().orderNo()));
    }
}