package Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClass.BaseClass;




public class SearchFlights extends BaseClass {

		public void BookAFlight() {
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="li[@id='tab-cheapest']")
		private WebElement CheapestFlights;
		@FindBy(xpath="button[contains(@class='btn-cta-1st'])[1]")
		private WebElement selectButton;
		
		
		
		public WebElement CheapestFlights() {
			return CheapestFlights;
		}
		
		public WebElement selectButton() {
			return selectButton;
		}
}