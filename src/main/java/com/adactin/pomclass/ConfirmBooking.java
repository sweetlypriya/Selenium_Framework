package com.adactin.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmBooking {
	
	public WebDriver driver;
	
	@FindBy(id="my_itinerary")
	private WebElement itineraryButton;

	public WebElement getItineraryButton() {
		return itineraryButton;
	}
	
	public ConfirmBooking(WebDriver d) {
		
		driver=d;
		PageFactory.initElements(driver, this);
	}
	

}
