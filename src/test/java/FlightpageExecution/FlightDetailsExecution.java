package FlightpageExecution;

import BaseClass.BaseClass;
import Locators.FlightDetails;
import Locators.TravelerDetails;

public class FlightDetailsExecution extends TravelerDetails{

		public static void Flights() {
	       BaseClass.checkbox(new FlightDetails().Flights());
	    }
		
		public static void oneWay() {
		       BaseClass.checkbox(new FlightDetails().OneWay());
		    }
		
		public static void Departure(String departure) {
	        BaseClass.sendkeys(new FlightDetails().departure(),departure);
	    }

		public static void Destination(String Destination) {
	        BaseClass.sendkeys(new FlightDetails().OneWay());
	    }

		public static void DepartureDate(String DepartureDate) {
	        BaseClass.sendkeys(new FlightDetails().OneWay());
	    }

		public static void TravelerCount(String TravelerCount) {
	        BaseClass.sendkeys(new FlightDetails().OneWay());
	    }

		public static void SearchFlights() {
		       BaseClass.checkbox(new FlightDetails().SearchFlights());
		    }
			
		
}
