package com.OHRM.automation.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.OHRM.automation.pages.ORHRM_LoginPage;
import com.OHRM.automation.pages.ORHRM_PIMPage;
import com.ORHRM.automation.base.ORHRMBaseTest;

public class ORHRM_PIMTest  extends  ORHRMBaseTest{
	
	 ORHRM_PIMPage PIM;
	
	@BeforeMethod
	
	public void loginsetup() throws InterruptedException
	{
		ORHRM_LoginPage lp=new ORHRM_LoginPage(driver);
		lp.Login_details("Admin","admin123");
		Thread.sleep(1000);
		PIM=new ORHRM_PIMPage(driver); 

	}
	
	@Test (enabled=false)
	
	public void PIM_Employee_INfo_TC1()
	{
		PIM.ClickPIMMenu();
		String PIM_Page=PIM.ClickPIMMenu();
		System.out.println(PIM_Page+ "Page is displayed successfully"); //TC_ORHRM_PIM_001
		
	}
	
	@Test (enabled=false)
	
	public void PIM_Employee_List_TC2()
	{
	//PIM.Print_Emp_record();
	PIM.ClickPIMMenu();
	
			PIM.Print_Emp_record(); //TC_ORHRM_PIM_002
			
			
	}
	
@Test(enabled=false)
public void Emp_ID_valida_TC3()

{
	
	PIM.ClickPIMMenu();
	String EMP_ID_value=PIM.Auto_EmpID();   //TC_ORHRM_PIM_003

	System.out.println("Emp ID is auto generated and ID is "+EMP_ID_value);
	
	 //Validation
	
	//EMP_ID is not Empty
	Assert.assertFalse(EMP_ID_value.isEmpty() ,"Employee ID is not generated");
	
	//EMP ID should be numeric
	
	Assert.assertTrue(EMP_ID_value.matches("\\d+"), "Emplyoee ID should contain only numeric");
		
	}
	
	
@Test(enabled=true)
public void Add_Emp_details()

{
	
	PIM.ClickPIMMenu();
	PIM.Auto_EmpID(); 
	PIM.Create_UserLogin("Maggi","Kurup","maggikurup","kurup123","kurup123");
	//PIM.EmpName_details("Maggi", "Kurup");//TC_ORHRM_PIM_004
	
	//Success validation
	
	String Succ_msg=PIM.Afteremp_Success_valid();
	System.out.println("After Employee Creation Succ_msg is:\n" +Succ_msg);
	
	//Success message Verification
	
	/*String ToastMessageTitle=PIM.Succ_1_valid();
	Assert.assertTrue(ToastMessageTitle.contains( "Success"),"Success Title is not displayed");
	Assert.assertTrue(ToastMessageTitle.contains( "Successfully Saved"),"Successfully saved message is not displayed");*/
	
	String Personal_Page=PIM.Personal_detPage();
	System.out.println(Personal_Page +" is displayed sucessfully");
}
@Test(enabled=false)
public void ProfilePicUpload() 
  {
	
	PIM.ClickPIMMenu();
	PIM.Auto_EmpID();   
	PIM.EmpName_details("Maggi", "Kurup");
	String Personal_Page=PIM.Personal_detPage();
	System.out.println(Personal_Page +" is displayed sucessfully");

	//Search Employee
	
	//PIM.Search_Emp("Maggi Kurup");
	
	String ImagePath="/Users/selvasubbiramaniyam/Documents/Butterfly.jpg";
	PIM.Upload_Picture(ImagePath);
	String Pic_Succ_msg=PIM.Afteremp_Success_valid();
	System.out.println("After Employee Creation Succ_msg is:\n" +Pic_Succ_msg); //TC_ORHRM_PIM_009
  }

@Test(enabled=false)
public void Update_Personal_Details()
{
	
	PIM.ClickPIMMenu();
	PIM.EmpName_details("Maggi", "Kurup");
	PIM.Personal_detPage();
	PIM.Emp_Personal_Details_update("DX890");
	PIM.Datepic("november","2027", "22");
	//PIM.Calendar_DropDown("January", "2020","17");
	PIM.Select_Nationality("JAPANESE");
	PIM.Select_MartialSta("Married");
	PIM.Radio_BtnSelection();
	PIM.Personal_Details_Save();
	
	}
	
	
	
	
	
	
	
	
	

}
