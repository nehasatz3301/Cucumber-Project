Feature: Hotel Booking in adactin hotel application

  Scenario Outline: Booking a hotel with valid details
    Given User launches the Adactin hotel application "<url>"
    When User logs in with username "<username>" and password "<password>"
    And User selects location "<location>", hotel "<hotel>", room type "<roomType>", number of rooms "<noOfRooms>"
    And User enters check-in date "<checkInDate>" and check-out date "<checkOutDate>"
    And User selects adults "<adultsPerRoom>" and children "<childrenPerRoom>" per room
    And User clicks the search button
    And User selects the first available hotel and continues
    And User enters booking details: first name "<firstName>", last name "<lastName>", address "<billingAddress>"
    And User enters credit card "<creditCardNo>", type "<creditCardType>", expiry month "<expiryMonth>" and year "<expiryYear>", CVV "<cvvNumber>"
    And User clicks the book now button

    Examples: 
      | url                          | username     | password       | location | hotel       | roomType | noOfRooms | checkInDate | checkOutDate | adultsPerRoom | childrenPerRoom | firstName | lastName | billingAddress      | creditCardNo     | creditCardType | expiryMonth | expiryYear | cvvNumber |
      | https://adactinhotelapp.com/ |Sneha3301  | Sneha@1234 | Sydney   | Hotel Creek | Standard |         2 | 10/05/2025  | 12/05/2025   |             2 |               0 | John      | Doe      | 123 Main St, Sydney | 1234567890123456 | VISA           | May         |       2026 |       123 |
