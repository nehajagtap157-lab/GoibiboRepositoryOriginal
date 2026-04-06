package Pages;


import Factory.DriverFactory;
import Factory.DriverFactory.*;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BuyInsurancePlans {

	WebDriver driver;
	public BuyInsurancePlans()
	{
		//this.driver=driver;
		driver=DriverFactory.getDriver();
	}
	public static By closeloginpopup=By.xpath("//span[@class=\"logSprite icClose\"]");//Close Login/Signup popup.
	public void closeloginpopup()
	{
		driver.findElement(closeloginpopup).click();
		System.out.println("Closing login popup successfully");
	}
	public static By Insurance=By.xpath("//span[text()='Insurance']");//click on Insurance menu
	public void ClickonInsuranceMenu() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(Insurance).click();
		//Thread.sleep(3000);
	}
	//@FindBy(xpath="//span[contains(text(),'VIEW PLANS')")
	//public static By ClickViewPlans=By.xpath("//span[contains(text(),'VIEW PLANS')");
	public static By ClickViewPlans=By.xpath("//*[text()='VIEW PLANS']");
	
	public static By ErrorMsg=By.xpath("//p[@class=\"TextStylesstyle__ParaTagStyle-sc-1ci0hiy-5 ybhTh\"]");//error message when destination not selected 
	//WebElement msg=ErrorMsg;
	public String PrintErrormessage() throws InterruptedException
	{
		
		//String Err=((WebElement) ErrorMsg).getText();
		String Err=driver.findElement(ErrorMsg).getText();
		return Err;
		
		
	}
	public void clickonViewPlansButton() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		//ClickonInsuranceMenu();
		//List<WebElement>viewbuttonclick=(List<WebElement>) driver.findElement((By) ClickViewPlans);				
		//driver.findElement(((WebElement) ClickViewPlans).click();
		driver.findElement(ClickViewPlans).click();
		//((WebElement) ClickViewPlans).click();
		//System.out.println("Error message is: "+((WebElement) ErrorMsg).getText());
		
	}
}

