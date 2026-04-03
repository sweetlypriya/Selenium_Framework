package com.adactin.stepdefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import com.adactin.baseclass.BaseClass;
import com.adactin.pageobjmanager.PageObjectManager;
import com.adactin.propertiesconfig.ConfigReader;
import com.adactin.runner.RunnerClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {
	
	public static WebDriver driver=RunnerClass.driver;
	
	ConfigReader config;
	
	@Given("user Can Launch Url of Adactin")
	public void user_can_launch_url_of_adactin() throws IOException {
		
		config = new ConfigReader();
		
		urlLaunch(config.getUrl());
	   
	}
	
	PageObjectManager p = new PageObjectManager(driver);
	
	//LoginPage l = new LoginPage(driver);
	
	@When("user Can Enter The Username In Username Field")
	public void user_can_enter_the_username_in_username_field() {
		
		enterValues(p.getLogin().getUser(), config.getUserName());
	    
	}
	
	@When("user Can Enter The Password In Password Field")
	public void user_can_enter_the_password_in_password_field() {
	    
		enterValues(p.getLogin().getPassword(), config.getPassWord());
		
	}
	
	@When("user Can Click The Login button and Enter The Into Adactin")
	public void user_can_click_the_login_button_and_enter_the_into_adactin() {
	    
		clickOnElement(p.getLogin().getLogin());
		
	}
	
	//SearchHotel sh = new SearchHotel(driver);
	
	@When("user can Select The Location")
	public void user_can_select_the_location() {
	   
		selectDropdowns(p.getSearch().getLocation(), "visibleText", "Paris");
		
	}
	
	@When("user Can Select The Hotels")
	public void user_can_select_the_hotels() {
	    
		selectDropdowns(p.getSearch().getHotels(), "index", "1");
		
	}
	
	@When("user Can Select The Room Type")
	public void user_can_select_the_room_type() {
	  
		selectDropdowns(p.getSearch().getRoomType(),"visibleText","Super Deluxe");
		
	}
	
	@When("user Can Select No Of Rooms")
	public void user_can_select_no_of_rooms() {
	   
		selectDropdowns(p.getSearch().getNoOfRooms(), "index","1");
		
	}
	
	@When("user Can Select Check In Date")
	public void user_can_select_check_in_date() {
	    
		enterValues(p.getSearch().getCheckIndate(), "27/03/2024");
		
	}
	
	@When("user Can Select Check Out Date")
	public void user_can_select_check_out_date() {
	    
		enterValues(p.getSearch().getCheckOutDate(), "29/03/2024");
		
	}
	
	@When("user Can Select No of Adults Per Room")
	public void user_can_select_no_of_adults_per_room() {
		
		selectDropdowns(p.getSearch().getAdults(), "index","2");
		
	}
	
	@When("user Can Select No Of Children Per Room")
	public void user_can_select_no_of_children_per_room() {
	    
		selectDropdowns(p.getSearch().getChildren(), "index","2");
		
	}
	
	@Then("user Can Click The Search button and Enter The next Page")
	public void user_can_click_the_search_button_and_enter_the_next_page() {
	    
		clickOnElement(p.getSearch().getSearch());
		
	}
	
	//SelectHotel slct = new SelectHotel(driver);
	
	@When("user Can Check Every Hotel details and Price Details and Select the Hotel")
	public void user_can_check_every_hotel_details_and_price_details_and_select_the_hotel() {
	    
		clickOnElement(p.getSelect().getRadioButton());
		
	}
	
	@Then("user Can Click On the Continue button and Goes To The Next Page")
	public void user_can_click_on_the_continue_button_and_goes_to_the_next_page() {
		
		clickOnElement(p.getSelect().getContinueButton());
	   
	}
	
	//BookHotel bh = new BookHotel(driver);
	
	@When("user Can Enter First Name")
	public void user_can_enter_first_name() {
	   
		enterValues(p.getBook().getFirstName(), config.getFirst());
		
	}
	
	@When("user can Enter Last Name")
	public void user_can_enter_last_name() {
	   
		enterValues(p.getBook().getLastName(), config.getLast());
		
	}
	
	@When("user Can Enter Billing Address")
	public void user_can_enter_billing_address() {
	    
		enterValues(p.getBook().getAddress(), config.getAdd());
		
	}
	
	@When("user Can Enter sixteen Digit Credit Card Number")
	public void user_can_enter_sixteen_digit_credit_card_number() {
	
		enterValues(p.getBook().getCcNo(), config.getCc());
		
	}
	
	@When("user Can Select Credit Card Type")
	public void user_can_select_credit_card_type() {
	    
		selectDropdowns(p.getBook().getCcType(), "visibleText","American Express");
		
	}
	
	@When("user Can Select Credit Card Expiry Month")
	public void user_can_select_credit_card_expiry_month() {
	    
		selectDropdowns(p.getBook().getCcExpiryMonth(),"value", "3");
		
	}
	
	@When("user Can Select Credit Card Expiry Year")
	public void user_can_select_credit_card_expiry_year() {
	    
		selectDropdowns(p.getBook().getCcExpiryYr(), "visibleText","2028");
		
	}
	
	@When("user can Enter Credit Card Cvv Number")
	public void user_can_enter_credit_card_cvv_number() {
	    
		enterValues(p.getBook().getCcCvv(), config.getCc());
		
	}
	
	@Then("user Can Click on Book Now button and Enter The Next Page")
	public void user_can_click_on_book_now_button_and_enter_the_next_page() throws InterruptedException {
	    
		clickOnElement(p.getBook().getBookNow());
		Thread.sleep(5000);
		
	}
	
	//ConfirmBooking cb = new ConfirmBooking(driver);
	
	@When("user Can Check Every Details and Click On My itinerary button")
	public void user_can_check_every_details_and_click_on_my_itinerary_button() {
	    
		clickOnElement(p.getConfirm().getItineraryButton());
		
	}
	
	@When("Take Screenshot of itinerary page")
	public void take_screenshot_of_itinerary_page() throws IOException {
		
		screenShot("itineray");
	    
	}
	






	

}
