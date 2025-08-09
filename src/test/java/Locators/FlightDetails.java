package Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlightDetails extends SearchFlights {
	
	
	public void FlightDet() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@id='flights'] ")
	private WebElement Flights;
	@FindBy(xpath="//input[@id='onewayTrip'] ")
	private WebElement OneWay;
	@FindBy(xpath="//input[@id='fs_originCity_0'] ")
	private WebElement departure;
	@FindBy(xpath="//input[@id='fs_destCity_0'] ")
	private WebElement destination;
	@FindBy(xpath="//input[@id='fs_departDate_0']")
	private WebElement departureDate;
	@FindBy(xpath="//div[@id='travellerButtonFlights']")
	private WebElement TravelerCount;
	@FindBy(xpath="//input[@id='searchNow']")
	private WebElement searchFlights;
	
	
	public WebElement Flights() {
		return Flights;
	}
	
	public WebElement OneWay() {
		return OneWay;
	}
	
	public WebElement departure() {
		return departure;
	}

	public WebElement destination() {
		return destination;
	}
	
	public WebElement departureDate() {
		return departureDate;
	}

	public WebElement TravelerCount() {
		return TravelerCount;
	}
	
	public WebElement flights() {
		return searchFlights;
	}
}

