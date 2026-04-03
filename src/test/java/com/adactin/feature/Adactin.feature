Feature: Book a hotel through Adactin
  Scenario: Login Adactin using login credentials
    Given user Can Launch Url of Adactin
    When user Can Enter The Username In Username Field
    And user Can Enter The Password In Password Field
    And user Can Click The Login button and Enter The Into Adactin
    
  Scenario: Search hotels by entering the details
  	When user can Select The Location
  	And user Can Select The Hotels
  	And user Can Select The Room Type
  	And user Can Select No Of Rooms
  	And user Can Select Check In Date
  	And user Can Select Check Out Date
  	And user Can Select No of Adults Per Room
  	And user Can Select No Of Children Per Room
  	Then user Can Click The Search button and Enter The next Page
  	
  Scenario: Select and Continue
  	When user Can Check Every Hotel details and Price Details and Select the Hotel
  	Then user Can Click On the Continue button and Goes To The Next Page
  	
 Scenario: Enter Personal and Card Details To Book Hotel
 		When user Can Enter First Name
 		And user can Enter Last Name
 		And user Can Enter Billing Address
 		And user Can Enter sixteen Digit Credit Card Number
 		And user Can Select Credit Card Type
 		And user Can Select Credit Card Expiry Month
 		And user Can Select Credit Card Expiry Year
 		And user can Enter Credit Card Cvv Number
 		Then user Can Click on Book Now button and Enter The Next Page
 		
 Scenario: Booking Confirmation
 		When user Can Check Every Details and Click On My itinerary button
 		And Take Screenshot of itinerary page
 		