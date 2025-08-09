package com.adac.locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class SearchLocators extends LoginPageLocator {
	
		public  SearchLocators() {
			PageFactory.initElements(driver, this);
		}
		
		
		@FindBy(xpath ="//select[@id='location']")
		private WebElement Location;
		
		@FindBy(xpath = "//select[@id='hotels']")
		private WebElement Hotels;
		
		@FindBy(xpath = "//select[@id='room_type']")
		private WebElement RoomType;
		
		@FindBy(xpath = "//select[@id='room_nos']")
		private WebElement Roomnos;
		
		@FindBy(xpath = "//input[@id='datepick_in']")
		private WebElement checkindate;
		
		@FindBy(xpath = "//input[@id='datepick_out']")
		private WebElement checkoutdate;
		
		@FindBy(xpath = "//select[@id='adult_room']")
		private WebElement adultroom;
		
		@FindBy(xpath = "//select[@id='child_room']")
		private WebElement childroom;
		
		@FindBy(xpath = "//input[@id='Submit']")
		private WebElement submit;

		

		public WebElement getLocation() {
			return Location;
		}

		public WebElement getHotels() {
		   return Hotels;
		}

		public WebElement getRoomType() {
		   return RoomType;
		}

		public WebElement getRoomnos() {
		   return Roomnos;
		}

		public WebElement getcheckindate() {
		   return checkindate;
		}

		public WebElement getcheckoutdate() {
			return checkoutdate;
		}
						   
		public WebElement getadultroom() {
			return adultroom;
		}
		
		public WebElement getchildroom() {
			return childroom;
		}
		
		public WebElement getsubmit() {
			return submit;
		}
}
