package com.adactin.propertiesconfig;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	public static Properties p;
	
	public ConfigReader() throws IOException {
		
		File f = new File("/Users/sweetlypriya/eclipse-workspace/AdactinCucumber/AdactinConfig.properties");
		FileInputStream fi = new FileInputStream(f);
		p= new Properties();
		p.load(fi);
		
	}
	public String getUrl() {
		
		String refUrl = p.getProperty("url");
		return refUrl;
		
	}
	
	public String getUserName() {
		
		String refUser = p.getProperty("username");
		return refUser;
		
	}
	
	public String getPassWord() {
		
		String refPass = p.getProperty("password");
		return refPass;
		
	}
	
	public String getFirst() {
		
		String reffirst = p.getProperty("firstname");
		return reffirst;
		
	}
	
	public String getLast() {
		
		String refLast = p.getProperty("lastname");
		return refLast;
	}
	
	public String getAdd() {
		
		String refAddress = p.getProperty("address");
		return refAddress;
		
	}
	
	public String getCc() {
		
		String refCcNo = p.getProperty("creditcardno");
		return refCcNo;
	}
	
	public String getCvvNo() {
		
		String refCvv = p.getProperty("cvv");
		return refCvv;
	}
	
	
}
