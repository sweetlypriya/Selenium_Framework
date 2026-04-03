package com.adactin.runner;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.adactin.baseclass.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "/Users/sweetlypriya/eclipse-workspace/AdactinCucumber/src/test/java/com/adactin/feature/Adactin.feature",glue = "com.adactin.stepdefinition")
public class RunnerClass extends BaseClass{
	
	public static WebDriver driver;
	
	@BeforeClass
	public static void setUp() {
		driver=browserLaunch("chrome");
		maximizeScreen();
	}	

}
