package com.adactin.baseclass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

public static WebDriver driver;
	
	public static WebDriver browserLaunch(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		
		}
		else if (browser.equalsIgnoreCase("safari")) {
			WebDriverManager.safaridriver().setup();
			driver = new SafariDriver();
			
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			
		}
		return driver;
		
	}
	
	public static void urlLaunch(String url) {
		
		driver.get(url);
	}
	
	public static void maximizeScreen() {
		driver.manage().window().maximize();
		
	}
	
	public static void enterValues(WebElement ele , String values) {
		
		ele.sendKeys(values);
		
	}
	
	public static void clickOnElement(WebElement ele1) {
		ele1.click();
	}
	
	public static void screenShot(String fileName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File des = new File("/Users/sweetlypriya/eclipse-workspace/AdactinCucumber/ScreenShot//"+fileName+".jpeg");
		FileUtils.copyFile(src, des);
	}
	
	public static void selectDropdowns(WebElement ele,String selectionMethod,String value) {
		
		Select select = new Select(ele);
		
		if(selectionMethod.equalsIgnoreCase("visibleText")) {
			
			select.selectByVisibleText(value);
		}
		
		else if(selectionMethod.equalsIgnoreCase("value")) {
			select.selectByValue(value);
		}
		
		else if(selectionMethod.equalsIgnoreCase("index")) {
			
			int indexValue = Integer.parseInt(value);
			select.selectByIndex(indexValue);
			
		}
		else {
			System.out.println("Invalid selection method: " + selectionMethod);
        }
		}
	
	public static void dataRead(String fileName,int sheetIndex,int rowIndex,int cellIndex) throws IOException {
		
		File f = new File("/Users/sweetlypriya/eclipse-workspace/Adactin/Excel/"+fileName+".xlsx");
		FileInputStream fis = new FileInputStream(f);
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sheetAt = wb.getSheetAt(sheetIndex);
		Row row = sheetAt.getRow(rowIndex);
		Cell cell = row.getCell(cellIndex);
		CellType cellType = cell.getCellType();
		
		if(cellType.equals(CellType.STRING))
		{
			String stringCellValue = cell.getStringCellValue();
			System.out.println(stringCellValue);
		}
		else if(cellType.equals(cellType.NUMERIC)) {
			
			double numericCellValue = cell.getNumericCellValue();
			System.out.println(numericCellValue);
		}	
	}
		
	


}
