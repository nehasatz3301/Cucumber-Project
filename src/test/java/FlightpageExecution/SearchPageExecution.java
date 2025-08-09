package FlightpageExecution;

import com.adac.locators.BookAHotel;

import BaseClass.BaseClass;


public class SearchPageExecution extends FlightDetailsExecution {
	public static void firstName(String firstName) {
        BaseClass.sendkeys(new BookAHotel().firstname(), firstName);
    }

}
