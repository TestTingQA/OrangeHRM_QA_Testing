package com.OHRM.automation.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.OHRM.automation.pages.ORHRM_Leavepage;
import com.OHRM.automation.pages.ORHRM_LoginPage;
import com.OHRM.automation.pages.ORHRM_PIMPage;
import com.ORHRM.automation.base.ORHRMBaseTest;

public class ORHRM_LeaveTest  extends ORHRMBaseTest 
{
	
	ORHRM_Leavepage Lv;
	ORHRM_LoginPage lg;
	ORHRM_PIMPage PM;
	
	
	
	@BeforeMethod
	public void LoginSetup() throws InterruptedException
	{
		
	 Lv=new ORHRM_Leavepage(driver);
	lg=new ORHRM_LoginPage(driver);
    PM=new ORHRM_PIMPage(driver);
	
	
	
		
		lg.Login_details("Admin","admin123");
		Thread.sleep(1000);
		
	}
	
	@Test(enabled=false)
	public void PIM_emp_creation()
	
	{
		
		
		PM.ClickPIMMenu();
		PM.Auto_EmpID(); 
		PM.Create_UserLogin("Maggi","Kurup","maggikurup","kurup123","kurup123");
	
		//Success validation
		
		String Succ_msg=PM.Afteremp_Success_valid();
		System.out.println("After Employee Creation Succ_msg is:\n" +Succ_msg);
		
		//Success message Verification
		
		String Personal_Page=PM.Personal_detPage();
		System.out.println(Personal_Page+ "  is displayed sucessfully");
	}
	
	
	@Test(enabled=true)
	public void Leave_Entitlement_Management_Func() throws InterruptedException
	{
		
		Lv.Leave_page();
		Lv.Add_Entitl("maggi","20");	
		
		
		
	}
	
	@Test(enabled=false)
	public void Searc_emp_leaveEntil()
	{
		
		Lv.Search_Emp_Entil("kurup");
		
		
		
	}
	
	@Test(enabled=false)
	public void Admin_leaveApp() throws InterruptedException
	{
	
	Lv.Admin_Leave_Approval();
	
	}
}
	
	
	
	
	
	
