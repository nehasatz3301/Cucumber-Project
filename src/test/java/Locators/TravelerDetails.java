package Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TravelerDetails extends SearchFlights {
	public void TravelerDet() {
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(xpath="//input[@name='travelers[0].Email'] ")
	private WebElement email;
	@FindBy(xpath="//input[@placeholder='First Name'] ")
	private WebElement FirstName;
	@FindBy(xpath="//input[@placeholder='Middle Name']")
	private WebElement MiddleName;
	@FindBy(xpath="//input[@name='travelers[0].LastName']")
	private WebElement LastName;
	@FindBy(xpath="")
	private WebElement DOB;
	@FindBy(xpath="")
	private WebElement Gender;
	@FindBy(xpath="")
	private WebElement PassportDetails;
	@FindBy(xpath="")
	private WebElement IssuingDate;
	@FindBy(xpath="")
	private WebElement ExpiringDate;
	@FindBy(xpath="")
	private WebElement IssuingCountry;
	
	
	
	public WebElement Email() {
		return email;
	}

	public WebElement FirstName() {
		return FirstName;
	}
	
	public WebElement MiddleName() {
		return MiddleName;
	}

	public WebElement LastName() {
		return LastName;
	}
	
	public WebElement DOB() {
		return DOB;
	}
	

	public WebElement Gender() {
		return Gender;
	}
	

	public WebElement PassportDetails() {
		return PassportDetails;
	}
	

	public WebElement IssuingDate() {
		return IssuingDate;
	}
	

	public WebElement ExpiringDate() {
		return ExpiringDate;
	}
	
	public WebElement IssuingCountry() {
		return IssuingCountry;
	}
}

