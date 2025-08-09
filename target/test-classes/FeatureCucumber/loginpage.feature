Feature: Booking Flights

  Scenario Outline: Search for flights
    Given User launches the Cheapair website
    And User selects the "One Way" option
    And User selects departure city as "<fromCity>"
    And User selects destination city as "<toCity>"
    And User selects the departure date as "<departDate>"
    And User selects "<travelerCount> Traveler"
    When User clicks on "Search Flights"
    Then List of available flights should be displayed

    Examples: 
      | fromCity             | toCity                 | departDate | travelerCount | travelClass |
      | Chennai, India (MAA) | Delhi, India (DEL)     | 04/25/2025 |             1 | Coach       |
      | Mumbai, India (BOM)  | Bangalore, India (BLR) | 05/01/2025 |             2 | Business    |
