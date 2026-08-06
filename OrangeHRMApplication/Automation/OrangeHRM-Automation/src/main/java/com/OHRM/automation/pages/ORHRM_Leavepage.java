package com.OHRM.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.OHRM.automation.utils.ORHRM_CommonMethods;

public class ORHRM_Leavepage  extends ORHRM_CommonMethods
{
	
	public ORHRM_Leavepage(WebDriver driver)
	{
		super(driver);
	}
	
	
	//Locators
	
	By Leave_tag=By.xpath("//li[normalize-space()='Leave']");
	By leave_list=By.xpath("//h5[normalize-space()='Leave List']");
	By Entitlment=By.xpath("//span[text()='Entitlements ']");
	By Entil_Dropdown=By.xpath("//ul[@role='menu']//li");
	By Emp_Entitlm=By.xpath("//a[text()='Employee Entitlements']");
	
//Add Entitlement /Emp_Entitlments
	By Emp_name=By.xpath("//input[@placeholder='Type for hints...']");

//Auto Complete
	By Emp_name_autosugg=By.xpath("//div[@role='listbox']//span");
	By Lev_typ=By.xpath("//label[text()='Leave Type']/following::div[text()='-- Select --']");	
	By lev_typ_value=By.xpath("//div[@role='listbox']//span");
	By Entitl_days=By.xpath("//label[text()='Entitlement']/following::input");
	By Entl_save_btn=By.xpath("//button[@type='submit']");
	By Pop_Confirm=By.xpath("//button[normalize-space()='Confirm']");
	By Success_msg=By.xpath("//div[contains(@class,'oxd-toast--success')]");
	By Loader=By.className("oxd-form-loader");
	
	
//Emp_Entitlments
	By Search_btn=By.xpath("//button[@type='submit']");
	By record=By.xpath("//div[contains(@class,'orangehrm-vertical-padding')]//span");
	By Record_Details_hea=By.xpath("//div[@role='table']//div[@class='oxd-table-card']");
	
	By Record_Details_valu=By.xpath("//div[@role='table']//div[@class='oxd-table-card']");
	
	//Emp_Login_Entitlment
	
	By My_Entitl= By.xpath("//a[text()='My Entitlements']");
	
	//Apply Leave
	
	By Apply_btn=By.xpath("//a[text()='Apply']");
	By EmpLeavetype_drp=By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']");
	By Leave_FromDate_click=By.xpath("//label[text()='From Date']/ancestor::div[contains(@class,'oxd-grid-item')]//input");
	By Lev_FrmDate_month=By.xpath("//div[@class='oxd-date-input-calendar']//li[@class='oxd-calendar-selector-month']");
	By fromDate_mon_list= By.xpath("//ul[@class='oxd-calendar-dropdown']//li");
	
	By leaveFrmDate_year_click=By.xpath("//div[@class='oxd-date-input-calendar']//li[@class='oxd-calendar-selector-year']");
	By fromDate_year_list= By.xpath("//ul[@class='oxd-calendar-dropdown']//li");
	
	By Leave_TODate_click=By.xpath("//label[text()='To Date']/ancestor::div[contains(@class,'oxd-grid-item')]//input");
	By Lev_TODate_month=By.xpath("//div[@class='oxd-date-input-calendar']//li[@class='oxd-calendar-selector-month']");
	By TODate_mon_list= By.xpath("//ul[@class='oxd-calendar-dropdown']//li");
	
	By leaveToDate_year_click=By.xpath("//div[@class='oxd-date-input-calendar']//li[@class='oxd-calendar-selector-year']");
	By ToDate_year_list= By.xpath("//ul[@class='oxd-calendar-dropdown']//li");
	By LEAVE_Apply_btn=By.xpath("//button[@type='submit']");
	
	//Admin Approval Leave
	
	By Leave_Rows_Value=By.xpath("//div[@class='oxd-table-body']//div[@role='row']");
	By Leave_Cell_value=By.xpath(".//div[@role='cell']");
	By Approve_btn = By.xpath(".//button[normalize-space()='Approve']");
	By Rej_btn = By.xpath(".//button[normalize-space()='Reject']");
	

	
	
	public void Leave_page()
	{
		WaitToVisible(Leave_tag).click();
		String leaveList_page=WaitToVisible(leave_list).getText();
		System.out.println(leaveList_page+ "is displayed ");
	}
	
	public void Add_Entitl(String em_name,String Ent_day) throws InterruptedException
	{
		WaitToClickable(Entitlment).click();
		List<WebElement>Entil_value=WaitAllEleVisible(Entil_Dropdown);
		for(WebElement en_value:Entil_value)
		{
			
			if(en_value.getText().equalsIgnoreCase("Add Entitlements"))
			{
			en_value.click();
			break;
			}
			
			
		}
		
		WaitToVisible(Emp_name).sendKeys(em_name);
		Thread.sleep(1000);
		
		//AutomComplete Suggestions
		
		List<WebElement>Auto_sugg=WaitAllEleVisible(Emp_name_autosugg);
		for(WebElement Emp_sel:Auto_sugg)
		{
			if(Emp_sel.getText().contains("Maggi"))
			{
			
			
			Emp_sel.click();
			break;
			
		}
			}
		
		WaitToClickable(Lev_typ).click();
		
		List<WebElement>Lev_type_Value=WaitAllEleVisible(lev_typ_value);
		for(WebElement Leave_drop:Lev_type_Value)
		{
			if(Leave_drop.getText().equalsIgnoreCase("US - Personal"))
			{
			
			
			Leave_drop.click();
			break;
			
		}
			}
		
		WaitToVisible(Entitl_days).sendKeys(Ent_day);
		driver.findElement(Entl_save_btn).click();
		
		//PopUp
		
		WaitToClickable(Pop_Confirm).click();
		WebElement success=WaitToVisible(Success_msg);
		
		System.out.println(	success.getText());
		
		
		
		
	}
	
	
	public void Search_Emp_Entil(String Exi_Empname)
	{
		WaitToVisible(Leave_tag).click();
		WaitToClickable(Entitlment).click();
		WaitToVisible(Emp_Entitlm).click();
		WaitToVisible(Emp_name).sendKeys(Exi_Empname);
		
		List<WebElement> AllEmp_name=WaitAllEleVisible(Emp_name_autosugg);
		
		for(WebElement Exi_Emp_names:AllEmp_name)
		{
			if(Exi_Emp_names.getText().contains("maggi"))
			{
			
			
				Exi_Emp_names.click();
			break;
			
		}
			}
		
		
		WaitToClickable(Search_btn).click();
		String RecordValue=WaitToClickable(record).getText();
		System.out.println(RecordValue+ " is Displayed");
		List<WebElement> rec_value=WaitAllEleVisible(Record_Details_valu);
		for(WebElement re:rec_value)
		{
			System.out.println(re.getText());
		}
	}
	
		
	public void Emp_Leave_Check()
	
	{
		WaitToClickable(Leave_tag).click();
		WaitToVisible(Entitlment).click(); 
		WaitToVisible(My_Entitl).click();
		String Emp_LeaveRecordValue=WaitToClickable(record).getText();
		System.out.println(Emp_LeaveRecordValue+ " is Displayed successfully");
		
		
	}
	
	public void Apply_Leave(String Frommonth,String Fromyear,String Fromdate,String Tomonth,String ToYear,String Todate) throws InterruptedException
	{
		WaitToClickable(Leave_tag).click();
		WaitToVisible(Apply_btn).click();
		InVisibleElement(Loader);
		WaitToClickable(EmpLeavetype_drp).click();
		WaitToClickable(lev_typ_value).click();
		WaitToClickable(Leave_FromDate_click).click();
		WaitToClickable(Lev_FrmDate_month).click();
		List<WebElement>from_month=WaitAllEleVisible(fromDate_mon_list);
		for(WebElement frmdate_month:from_month)
		{
			if(frmdate_month.getText().equalsIgnoreCase(Frommonth))
			{
				Thread.sleep(1000);
				frmdate_month.click();
				break;
			}
		}
	
		
		WaitToClickable(leaveFrmDate_year_click).click();
		
		List<WebElement>from_year=WaitAllEleVisible(fromDate_year_list);
		for(WebElement frmdate_year:from_year)
		{
			if(frmdate_year.getText().equalsIgnoreCase(Fromyear))
			{
				Thread.sleep(1000);
				frmdate_year.click();
				break;
			}
		}
	
		By Frm_dateSelection=By.xpath("//div[contains(@class,'oxd-calendar-date') and normalize-space()='"+Fromdate+"']");
		WaitToClickable(Frm_dateSelection).click();
		System.out.println("From date selected successfully");
		
		
//TO DATE:
		
		WaitToClickable(Leave_TODate_click).click();
		WaitToClickable(Lev_TODate_month).click();
		List<WebElement>ToDate_month=WaitAllEleVisible(TODate_mon_list);
		for(WebElement Todate_month:ToDate_month)
		{
			if(Todate_month.getText().equalsIgnoreCase(Tomonth))
			{
				Thread.sleep(1000);
				Todate_month.click();
				break;
			}
		}
	
		
		WaitToClickable(leaveToDate_year_click).click();
		
		List<WebElement>To_year=WaitAllEleVisible(ToDate_year_list);
		for(WebElement Todate_year:To_year)
		{
			if(Todate_year.getText().equalsIgnoreCase(ToYear))
			{
				Thread.sleep(1000);
				Todate_year.click();
				break;
			}
		}
	
		By To_dateSelection=By.xpath("//div[contains(@class,'oxd-calendar-date') and normalize-space()='"+Todate+"']");
		WaitToClickable(To_dateSelection).click();
		System.out.println("To date selected successfully");
		WaitToClickable(LEAVE_Apply_btn).click();
        WebElement success=WaitToVisible(Success_msg);
		
		System.out.println(	success.getText()+ "is displayed");
		
		
				
	}
	
	
	//Admin Leave Approval/ Reject
	
	
	public void Admin_Leave_Approval() throws InterruptedException
	{
		
		WaitToClickable(Leave_tag).click();
		WaitAllEleVisible(Leave_Rows_Value);
		//List<WebElement>Leave_rows=WaitAllEleVisible(Leave_Rows_Value);
		ScrollToElement(Leave_Rows_Value);
		/*while(driver.findElements(Leave_Rows_Value).size()>0)
			
		{
			List<WebElement>Leave_rows=WaitAllEleVisible(Leave_Rows_Value);
			WebElement rows=Leave_rows.get(0);
			
			List<WebElement>Leave_Cell=rows.findElements(Leave_Cell_value);
			
			String Leave_type=Leave_Cell.get(3).getText();
			//System.out.println(Rows.getText());
			String Leave_days=Leave_Cell.get(5).getText();
			
			double leavedays=Double.parseDouble(Leave_days);
			
			
			if(Leave_type.trim().equalsIgnoreCase("US - Personal") && leavedays>1)
					{
						System.out.println("Rejecting Leave:"+ Leave_days);
						System.out.println("Rejecting button:"+ rows.findElements(Rej_btn).size());
						rows.findElement(Rej_btn).click();
						
					}
			
			else if(Leave_type.trim().equalsIgnoreCase("US - Personal") && leavedays<=1)
			{
				System.out.println("Approving Leave:"+ Leave_days);
				System.out.println("Approving button:"+ rows.findElements(Approve_btn).size());
				rows.findElement(Approve_btn).click();
				
			}
			Thread.sleep(2000);
		}*/
		
		
		
		
		while(true)
		
		{
			List<WebElement>Leave_rows=WaitAllEleVisible(Leave_Rows_Value);
			
			if(Leave_rows.isEmpty()) 
			{
				break;
			}
			
			
			WebElement rows=Leave_rows.get(0);
			
			try {
			
			List<WebElement>Leave_Cell=rows.findElements(Leave_Cell_value);
			
			String Leave_type=Leave_Cell.get(3).getText();
			//System.out.println(Rows.getText());
			String Leave_days=Leave_Cell.get(5).getText();
			
			double leavedays=Double.parseDouble(Leave_days);
			
			
			if(Leave_type.trim().equalsIgnoreCase("US - Personal") && leavedays>1)
					{
						System.out.println("Rejecting Leave:"+ Leave_days);
						System.out.println("Rejecting button:"+ rows.findElements(Rej_btn).size());
						rows.findElement(Rej_btn).click();
						
					}
			
			else if(Leave_type.trim().equalsIgnoreCase("US - Personal") && leavedays<=1)
			{
				System.out.println("Approving Leave:"+ Leave_days);
				System.out.println("Approving button:"+ rows.findElements(Approve_btn).size());
				rows.findElement(Approve_btn).click();
				
			}
			
			wait.until(ExpectedConditions.stalenessOf(rows));
			}
		
			catch(Exception e)
			{
				
				System.out.println("Error processing row: "+e.getMessage());
				break;
			}
			
			
		
		
		
	}
	
	
	
	
	}}
	
	
	
	
	
	
	
	


