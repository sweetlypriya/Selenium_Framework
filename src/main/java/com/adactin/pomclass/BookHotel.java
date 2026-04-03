package com.adactin.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookHotel {
	
	public WebDriver driver;
	
	@FindBy(id="first_name")
	private WebElement firstName;
	
	@FindBy(id="last_name")
	private WebElement lastName;
	
	@FindBy(id="address")
	private WebElement address;
	
	@FindBy(xpath="//input[@name='cc_num']")
	private WebElement ccNo;
	
	@FindBy(xpath="//select[@name='cc_type']")
	private WebElement ccType;
	
	@FindBy(xpath="//select[@name='cc_exp_month']")
	private WebElement ccExpiryMonth;
	
	@FindBy(xpath="//select[@name='cc_exp_year']")
	private WebElement ccExpiryYr;
	
	@FindBy(id="cc_cvv")
	private WebElement ccCvv;
	
	@FindBy(xpath="//input[@value='Book Now']")
	private WebElement bookNow;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getAddress() {
		return address;
	}

	public WebElement getCcNo() {
		return ccNo;
	}

	public WebElement getCcType() {
		return ccType;
	}

	public WebElement getCcExpiryMonth() {
		return ccExpiryMonth;
	}

	public WebElement getCcExpiryYr() {
		return ccExpiryYr;
	}

	public WebElement getCcCvv() {
		return ccCvv;
	}
	
	public WebElement getBookNow() {
		return bookNow;
	}

	public BookHotel(WebDriver d) {
		
		driver=d;
		PageFactory.initElements(driver, this);
		
	}

}
