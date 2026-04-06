package com.POMTestCase;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import Pages.*;
import Factory.*;
import com.POMgoibibo.base.*;
public class POMTestcase extends POMTestBase{
	public static BuyInsurancePlans buy;
	
	/*public void closeloginsignuppopup()
	{
		buy.closeloginpopup();
	}*/
	@Test(priority = 0)
	public void InsurancePlanScenario1() throws InterruptedException
	{
	
		buy=new BuyInsurancePlans();
		buy.closeloginpopup();
		Thread.sleep(3000);
		buy.ClickonInsuranceMenu();
		System.out.println("This first Test case is Passed");
	}
	@Test
	public void verifyErrorMsgVIEWPLANSButtonWhenNoDestinationSelected() throws InterruptedException
	{
		buy=new BuyInsurancePlans();
		buy.closeloginpopup();
		Thread.sleep(3000);
		buy.ClickonInsuranceMenu();
		Thread.sleep(3000);
		buy.clickonViewPlansButton();
		Thread.sleep(3000);
		String ActualErr=buy.PrintErrormessage();//save returned Err in string variable
		
		String ExpectedErr="Please select your destination country";
		assertEquals(ActualErr,ExpectedErr,"Error message mismatch...!");
		if(ActualErr.equals(ExpectedErr))
		{
			System.err.println("Error message is: "+ActualErr);
		}
		
		System.out.println("Second Test Case Passed");
	}
}
