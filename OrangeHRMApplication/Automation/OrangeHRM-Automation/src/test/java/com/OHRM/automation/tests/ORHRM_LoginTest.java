package com.OHRM.automation.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.OHRM.automation.pages.ORHRM_LoginPage;
import com.ORHRM.automation.base.ORHRMBaseTest;

public class ORHRM_LoginTest extends ORHRMBaseTest {
	
	
	
	@Test(enabled=false)
	public void ValidLoginCredentials()
	{
		
		ORHRM_LoginPage lp=new ORHRM_LoginPage(driver);
		lp.Login_details("Admin","admin123");
		System.out.println("User Logged in Successfully");
		String Page_tit=lp.PageTitle();
		AssertJUnit.assertEquals(Page_tit, "Dashboard","Page not displayed");
		System.out.println(Page_tit);
	
		
	}
	
	@Test(enabled=true)
	public void InValidLoginCredentials()
	{
		
		ORHRM_LoginPage lp=new ORHRM_LoginPage(driver);
		lp.Login_details("Admin","admin12");
		String InvalidErrorMsg=lp.LoginError();
		System.out.println("Error message is:"+InvalidErrorMsg);
		
		
	}

}
