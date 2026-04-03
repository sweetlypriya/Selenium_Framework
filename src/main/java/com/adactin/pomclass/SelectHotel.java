package com.adactin.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotel {
	
	public WebDriver driver;
	
	@FindBy(xpath="//input[@type='radio']")
	private WebElement radioButton;
	
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement continueButton;

	public WebElement getRadioButton() {
		return radioButton;
	}

	public WebElement getContinueButton() {
		return continueButton;
	}
	
	public SelectHotel(WebDriver d) {
		
		driver=d;
		PageFactory.initElements(driver, this);
		
	}
	
	

}
