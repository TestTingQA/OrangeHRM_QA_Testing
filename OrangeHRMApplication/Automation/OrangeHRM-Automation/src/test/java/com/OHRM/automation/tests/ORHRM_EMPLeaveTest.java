package com.OHRM.automation.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.OHRM.automation.pages.ORHRM_Leavepage;
import com.OHRM.automation.pages.ORHRM_LoginPage;
import com.OHRM.automation.pages.ORHRM_PIMPage;
import com.ORHRM.automation.base.ORHRMBaseTest;

public class ORHRM_EMPLeaveTest  extends ORHRMBaseTest


{
 ORHRM_PIMPage pm;
 ORHRM_Leavepage lv;
 ORHRM_LoginPage lg;
 
 @BeforeMethod
	
public void LoginSetup()
{
	pm=new ORHRM_PIMPage(driver);
	lv=new ORHRM_Leavepage(driver);
	lg=new ORHRM_LoginPage(driver);
	
	lg.Login_details("maggikurup","kurup123");
	
	
}
 @Test (enabled=false)
public void EMP_Leave_Entitl()
{
	
	lv.Emp_Leave_Check();
	
	
}
 
 @Test(enabled=false)
 
 public void Apply_Leave() throws InterruptedException //TC_SL_Checkout_005
 {
	 
	 lv.Apply_Leave("august","2026","13","august","2026","15");
	 
	 
	 
	 
	 
 }
	
}
