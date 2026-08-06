package com.OHRM.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ORHRM_LoginPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public ORHRM_LoginPage(WebDriver driver)
	{
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		
	}
	
	//Locators
	
	By Username= By.name("username");
	By password=By.xpath("//input[@name='password']");
	By Log_Btn=By.xpath("//button[@type='submit']");
	By error=By.xpath("//p[text()='Invalid credentials']");
	By Title=By.xpath("//h6[text()='Dashboard']");
	
	
	public void Login_details(String User,String pass)
	{
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(Username)).sendKeys(User);
		//driver.findElement(Username).sendKeys(User);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(Log_Btn).click();
		
	}
	
	public String PageTitle()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(Title)).getText();
	
	}
	
	public String LoginError()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText();
		
	}
}
