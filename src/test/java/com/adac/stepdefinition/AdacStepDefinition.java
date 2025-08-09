package com.adac.stepdefinition;



import com.adac.pageExecution.BookAhotelExecution;
import com.adac.pageExecution.LoginPageExecution;
import com.adac.pageExecution.SearchLocatorExecution;
import com.adac.pageExecution.SelectLocatorExecution;

import BaseClass.BaseClass;
import io.cucumber.java.en.*;


public class AdacStepDefinition  {
	
	@Given("User launches the Adactin hotel application {string}")
    public void user_launches_the_adactin_hotel_application(String url) {
        // Code to launch the Adactin hotel application
        BaseClass.launchUrl(url);
    }

    @When("User logs in with username {string} and password {string}")
    public void user_logs_in_with_username_and_password(String username, String password) {
        LoginPageExecution.username(username);  // Pass the username parameter
        LoginPageExecution.password(password);  // Pass the password parameter
        LoginPageExecution.login();
    }

    @And("User selects location {string}, hotel {string}, room type {string}, number of rooms {string}")
    public void user_selects_location_and_hotel_and_room_type(String location, String hotel, String roomType, String noOfRooms) {
        SearchLocatorExecution.location(location);
        SearchLocatorExecution.hotels(hotel);
        SearchLocatorExecution.roomType(roomType);
        SearchLocatorExecution.roomNos(noOfRooms);
    }

    @And("User enters check-in date {string} and check-out date {string}")
    public void user_enters_check_in_and_check_out_dates(String checkInDate, String checkOutDate) {
        SearchLocatorExecution.checkindate(checkInDate);
        SearchLocatorExecution.checkoutdate(checkOutDate);
    }

    @And("User selects adults {string} and children {string} per room")
    public void user_selects_adults_and_children_per_room(String adultsPerRoom, String childrenPerRoom) {
        SearchLocatorExecution.adultroom(adultsPerRoom);
        SearchLocatorExecution.childroom(childrenPerRoom);
    }

    @And("User clicks the search button")
    public void user_clicks_the_search_button() {
        SearchLocatorExecution.submit();
    }

    @And("User selects the first available hotel and continues")
    public void user_selects_the_first_available_hotel_and_continues() {
        SelectLocatorExecution.radio();
        SelectLocatorExecution.proceed();
    }

    @And("User enters booking details: first name {string}, last name {string}, address {string}")
    public void user_enters_booking_details(String firstName, String lastName, String billingAddress) {
        BookAhotelExecution.firstName(firstName);
        BookAhotelExecution.lastName(lastName);
        BookAhotelExecution.addressBook(billingAddress);
    }

    @And("User enters credit card {string}, type {string}, expiry month {string} and year {string}, CVV {string}")
    public void user_enters_credit_card_details(String creditCardNo, String creditCardType, String expiryMonth, String expiryYear, String cvvNumber) {
        BookAhotelExecution.cardNumber(creditCardNo);
        BookAhotelExecution.cardType(creditCardType);
        BookAhotelExecution.expMonth(expiryMonth);
        BookAhotelExecution.expYear(expiryYear);
        BookAhotelExecution.CVVnumber(cvvNumber);
    }

    @And("User clicks the book now button")
    public void user_clicks_the_book_now_button() {
        BookAhotelExecution.BookHotel();
    }

    @Then("Order number should be generated and printed")
    public void order_number_should_be_generated_and_printed() {
        BookAhotelExecution.orderNumber();
    }
}