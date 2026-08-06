package com.OHRM.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.OHRM.automation.utils.ORHRM_CommonMethods;

public class ORHRM_PIMPage extends ORHRM_CommonMethods {
	

	
	
	public ORHRM_PIMPage(WebDriver driver)
	{
		super(driver); // So we are accessing Parent driver instead of writing this.driver=driver;
		
	}
	
	
	//Locators:
	
	//PIM Page
	
	By PIM_Menu=By.xpath("//span[text()='PIM']");
	
	By PIM_Page_Validation=By.xpath("//h5[text()='Employee Information']");
	
	By Emp_List= By.xpath("//a[text()='Employee List']");
	
	
	//By Empl_Records=
	By emp_reco=By.xpath("//div[@role='row']");
	By Add_Emp=By.xpath("//a[text()='Add Employee']");
	By Emp_id=By.xpath("//label[text()='Employee Id']//following::input[@class='oxd-input oxd-input--active']");
	By First_name=By.name("firstName");
	By Last_name=By.name("lastName");
	By Create_login_Toggle=By.xpath("//span[contains(@class,'oxd-switch-input-')]");
	By Username=By.xpath("//label[text()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	By status_radioBtn=By.xpath("//label[text()='Enabled']/span[@class='oxd-radio-input oxd-radio-input--active --label-right oxd-radio-input']");
	By Password=By.xpath("//label[text()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	By Confirm_paswrd=By.xpath("//label[text()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	By submit=By.xpath("//button[@type='submit']");
	
	//Personal Details Page
	By Succes_msg=By.xpath("//div[@class='oxd-toast-content oxd-toast-content--success']");
	By Succ1=By.xpath("//p[contains(@class,'oxd-toast-title')]");
	By PerDetPag=By.xpath("//h6[text()='Personal Details']");
	By SearchEMp=By.xpath("//label[text()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input[@placeholder='Type for hints...']");
	By Search_btn=By.xpath(" //button[@type='submit']");
	By Records_Select_Empid=By.xpath("//div[@class='orangehrm-container']//div[text()='0381']");
	By PROFILE_PIC=By.xpath("//div[@class='orangehrm-edit-employee-image']//img[@alt='profile picture']");
	By Select_Plus_btn=By.xpath("//button[contains(@class,'employee-image-action')]");
	//Wait to Invisible
	
	By Inv_loader=By.className("oxd-form-loader");
	
	By Inv_loader_2=By.className("oxd-loading-spinner-container");

	By Mac_Window_File=By.xpath("//input[@type='file']");
	By SaveBtn=By.xpath("//button[@type='submit']");
	
	//Personal Details
	
	By Driver_licn=By.xpath("//label[contains(normalize-space(.),'Driver')]/ancestor::div[contains(@class,'oxd-input-field')]//input");
	By lic_exp_date=By.xpath("//label[contains(.,'License Expiry Date')]/ancestor::div[contains(@class,'oxd-input-field')]//input");
	By Lic_exp_pick_date_alldata=By.xpath("//div[@class='oxd-calendar-date']");
	By Current_Month=By.xpath("//li[contains(@class,'calendar-selector-month')]//p");
	 
	By Current_yr=By.xpath("//li[contains(@class,'calendar-selector-year')]//p");
	By Future_DOY_Button=By.xpath("//i[@class='oxd-icon bi-chevron-right']/parent::button");
	//By Future_day=By.xpath(null)
			
	//DropDown loop Method
	By Drp_Curr_year=By.xpath("//li[contains(@class,'selector-year')]//p");
	By Drp_Curr_month=By.xpath("//li[contains(@class,'selector-month')]//p");
	By Drp_Curr_mon_dropselc=By.xpath("//li[contains(@class,'selector-month')]//i");
	
	By Drp_Curr_yr_dropselc=By.xpath("//li[contains(@class,'selector-year')]//i");
	
	//Other Details-->Nationality,MartialStatus,DoO,Gender--------------/////
	
	By Nationality=By.xpath("//label[text()='Nationality']/ancestor::div[contains(@class,'oxd-input-group')]//div[@class='oxd-select-text-input']");
	By Nation_Drovalues=By.xpath("//div[@class='oxd-select-option']//span");
	By Martial_Status=By.xpath("//label[text()='Marital Status']/ancestor::div[contains(@class,'oxd-input-group')]//div[@class='oxd-select-text-input']");
	By Martial_drovalue=By.xpath("//div[@class='oxd-select-option']//span");
	By Male_radioBtn=By.xpath("//input[@value='1']");
	By Female_btn=By.xpath("//label[normalize-space()='Female']");
	By Final_save_Btn=By.xpath("//div[contains(@class,'orangehrm-vertical-padding')]//button[text()=' Save ']");
	
	
	public String  ClickPIMMenu()
	{
		wait.until(ExpectedConditions.elementToBeClickable(PIM_Menu)).click();
	
		return wait.until(ExpectedConditions.visibilityOfElementLocated(PIM_Page_Validation)).getText();
	}
	
	
	
	public void Print_Emp_record()
	{
		
		
		WaitToVisible(Emp_List).click();
		List<WebElement>records=WaitAllEleVisible(emp_reco);
		for(WebElement ele:records)
		{
			System.out.println(ele.getText());
		}
		
	}
	
	public String Auto_EmpID()
	{
		driver.findElement(Add_Emp).click(); 
		 return wait.until(ExpectedConditions.visibilityOfElementLocated(Emp_id)).getAttribute("value");
		 
	}
	
	public void EmpName_details(String fname,String Lname)

	{
		WaitToVisible(Add_Emp).click();
		WaitToVisible(First_name).sendKeys(fname);
		driver.findElement(Last_name).sendKeys(Lname);
		WaitToClickable(submit).click();
		InVisibleElement(Inv_loader);
	}
		public void Create_UserLogin(String fname,String Lname,String username,String password,String Conf_password)
		{
			
			WaitToVisible(Add_Emp).click();
			WaitToVisible(First_name).sendKeys(fname);
			driver.findElement(Last_name).sendKeys(Lname);
			InVisibleElement(Inv_loader);
			
		WaitToVisible(Create_login_Toggle).click();
		WaitToVisible(Username).sendKeys(username);
		boolean emp_radio_status=Check_Status_Radio_Btn(status_radioBtn);
		System.out.println("Is Employee status Enabled: "+emp_radio_status);
		
		WaitToVisible(Password).sendKeys(password);
		WaitToClickable(Confirm_paswrd).sendKeys(Conf_password);
		
		WaitToClickable(submit).click();
		InVisibleElement(Inv_loader);
		
		}
		
	
	public String Afteremp_Success_valid()
	{
		
		return wait.until(ExpectedConditions.visibilityOfElementLocated(Succes_msg)).getText();
	}
	
	public String Succ_1_valid()
	{
		return WaitToVisible(Succes_msg).getText();
		
		
	}
	
	public String Personal_detPage()
	{
		
		return WaitToVisible(PerDetPag).getText();
		
		
	}
	
	public void Search_Emp(String Emp_name)
	{
		
		WaitToVisible(SearchEMp).sendKeys(Emp_name);
		driver.findElement(Search_btn).click();
		System.out.println("Records found should be displayed");
		WaitToVisible(Records_Select_Empid);
		ScrollToElement(Records_Select_Empid);
		//WaitToVisible(Records_Select_Empid).click();
		
		
	}
	public void Upload_Picture(String Imagefilepath)
	{
		
		driver.findElement(PROFILE_PIC).click();
		//WaitToVisible(Select_Plus_btn).click();
		WaitToVPresence(Mac_Window_File).sendKeys(Imagefilepath);
		WaitToClickable(SaveBtn).click();
		
		
	}
	
	public void Emp_Personal_Details_update(String Driv_lic)
	{
		InVisibleElement(Inv_loader);
		WaitToVisible(Driver_licn).sendKeys(Driv_lic);
		//ScrollToElement(lic_exp_date);
		
	}
	
	public void Datepic(String Expec_month,String Expec_year,String Expec_date) 
	
	{
		WaitToClickable(lic_exp_date).click();
		List<WebElement> Aldate=driver.findElements(Lic_exp_pick_date_alldata);
		System.out.println("Date Size:"+Aldate.size());
		
		while(true)
		{
			
			String acutal_mon=WaitToVisible(Current_Month).getText();
			String actual_yr=WaitToVisible(Current_yr).getText();
			
			if(acutal_mon.equalsIgnoreCase(Expec_month)&& actual_yr.equalsIgnoreCase(Expec_year))
			{
				break;
			}
			
			WaitToClickable(Future_DOY_Button).click();
		}
		
		//MEthod 1
		List<WebElement> Alldate=driver.findElements(Lic_exp_pick_date_alldata);
		int total_date=Alldate.size();
		
		/*for(int i=0;i<total_date;i++)
		{
			
			String Date_value=Alldate.get(i).getText();
			if(Date_value.equals("26"))
			{
				Alldate.get(i).click();
				break;
			}
		}*/
		
//---------Method 2-->Enhanced Loop	--------------///	
		
	
		for(WebElement Exp_date:Alldate)
		{
			
		
			if(Exp_date.getText().equals(Expec_date)) {
				
				Exp_date.click();
				break;
			}
			
			
		}
		
		
		
	}
	
//-----------//Method 3----------------////
	
	// Calendar  DropDown Each Loop// with dropdown selection
	
	public void Calendar_DropDown(String month,String year,String day )
	{
		
		    WaitToVisible(lic_exp_date).click();
			
			WaitToClickable(Drp_Curr_mon_dropselc).click();
			driver.findElement(By.xpath("//li[text()='"+month+"']")).click();
			WaitToClickable(Drp_Curr_yr_dropselc).click();
			driver.findElement(By.xpath("//li[text()='"+year+"']")).click();
			//selection day
		By drop_day=By.xpath("//div[text()='"+day+"']");
		WaitToClickable(drop_day).click();
		
			
			
		}
			
		
	public void Select_Nationality(String EXPCE_NATIONA)
	{
		
		WaitToVisible(Nationality).click();
		List<WebElement> nation_values=WaitAllEleVisible(Nation_Drovalues);
		
		for(WebElement Expc_country:nation_values)
		{
			if(Expc_country.getText().equalsIgnoreCase(EXPCE_NATIONA)) 
			{
				Expc_country.click();
				break;
			}
		}}
	
	
	public void Select_MartialSta(String Expec_Martial)
	{
		
		WaitToVisible(Martial_Status).click();
		List<WebElement> MARTI_values=WaitAllEleVisible(Martial_drovalue);
		
		for(WebElement Expc_Marti:MARTI_values)
		{
			if(Expc_Marti.getText().equalsIgnoreCase(Expec_Martial)) 
			{
				Expc_Marti.click();
				break;
			}
		}}
	
	public void Radio_BtnSelection()
	{
		
		WaitToVisible(Female_btn);
		Radio_Btn(Female_btn);
		
	}
		
	public void Personal_Details_Save()
	{
		WaitToClickable(Final_save_Btn).click();
		System.out.println("Finally " +WaitToVisible(Succes_msg).getText()+" message is displayed");
	}
	}
	
	





