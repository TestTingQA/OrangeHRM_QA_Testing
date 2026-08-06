package com.OHRM.automation.utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ORHRM_CommonMethods {
	
	protected WebDriver driver; // Using protected so  child from different packages can access //Current Class Variable
	protected JavascriptExecutor js;
	protected WebDriverWait wait;
	
	public ORHRM_CommonMethods(WebDriver driver)//--> Instance Variable 

	{
		this.driver=driver; //this.driver refers current class variable //(==driver refers instance/base test variable)
		js=(JavascriptExecutor)driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
	}
	
	public void ScrollToElement(By locator)

	{
		WebElement element=driver.findElement(locator);
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		System.out.println("Scrolled Page successfully");
		
	}
	
	
	public void JustScroll()
	{
		
		js.executeScript("window.scrollBy(0,600)");
		System.out.println("Page Just Scrolled Successfully");
	}
	

	public WebElement  WaitToVisible(By locator)
	{
		
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	public WebElement WaitToClickable(By locator)
	{
	 return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	//TO PRINT ALL ELEMENTS IN THE TABLE/RECORDS
	
	public List<WebElement> WaitAllEleVisible(By locator)
	{
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));	
		
	
	}
	
	public WebElement WaitToVPresence(By locator)
	{
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		
		
	}
	
	public boolean InVisibleElement(By locator)
	{
		
		return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}
	
//------ RADIO BUTTON SELECTION------//
	
	public void Radio_Btn(By locator)
	{
		
		WebElement Click_radio=WaitToClickable(locator);
			Click_radio.click();
		
	}
	
	
	public boolean  Check_Status_Radio_Btn(By locator)
	{
		WebElement Status_radio=driver.findElement(locator);
		
		String Radio_sts=Status_radio.getAttribute("class");
		return Radio_sts.contains("oxd-radio-input--active");
		
	}
	
	
	
}

