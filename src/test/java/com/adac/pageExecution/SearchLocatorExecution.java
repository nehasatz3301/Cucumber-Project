package com.adac.pageExecution;

import com.adac.locators.SearchLocators;

import BaseClass.BaseClass;

public class SearchLocatorExecution extends LoginPageExecution {
	
	public static void location(String loc) {
        BaseClass.dropDown(new SearchLocators().getLocation(), loc);
    }

    public static void hotels(String hotel) {
        BaseClass.dropDown(new SearchLocators().getHotels(), hotel);
    }

    public static void roomType(String roomType) {
        BaseClass.dropDown(new SearchLocators().getRoomType(), roomType);
    }

    public static void roomNos(String noOfRooms) {
        BaseClass.dropDown(new SearchLocators().getRoomnos(), noOfRooms);
    }

    public static void checkindate(String checkInDate) {
        BaseClass.clear(new SearchLocators().getcheckindate());
        BaseClass.sendkeys(new SearchLocators().getcheckindate(), checkInDate);
    }

    public static void checkoutdate(String checkOutDate) {
        BaseClass.clear(new SearchLocators().getcheckoutdate());
        BaseClass.sendkeys(new SearchLocators().getcheckoutdate(), checkOutDate);
    }

    public static void adultroom(String adults) {
        BaseClass.dropDown(new SearchLocators().getadultroom(), adults);
    }

    public static void childroom(String children) {
        BaseClass.dropDown(new SearchLocators().getchildroom(), children);
    }

    public static void submit() {
        BaseClass.click(new SearchLocators().getsubmit());
    }
}