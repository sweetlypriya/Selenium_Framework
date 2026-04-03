package com.adactin.pageobjmanager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.adactin.pomclass.BookHotel;
import com.adactin.pomclass.ConfirmBooking;
import com.adactin.pomclass.LoginPage;
import com.adactin.pomclass.SearchHotel;
import com.adactin.pomclass.SelectHotel;

public class PageObjectManager {
	
	
	public WebDriver driver;
	
	private LoginPage login;
	
	private SearchHotel search;
	
	private SelectHotel select;
	
	private BookHotel book;
	
	private ConfirmBooking confirm;

	public LoginPage getLogin() {
		
		login = new LoginPage(driver);
		return login;
	}

	public SearchHotel getSearch() {
		
		search = new SearchHotel(driver);
		return search;
	}

	public SelectHotel getSelect() {
		
		select = new SelectHotel(driver);
		return select;
	}

	public BookHotel getBook() {
		
		book = new BookHotel(driver);
		return book;
	}

	public ConfirmBooking getConfirm() {
		
		confirm = new ConfirmBooking(driver);
		return confirm;
	}
	
	public PageObjectManager(WebDriver d) {
		
		driver=d;
		PageFactory.initElements(driver, this);
		
	}
	

}
