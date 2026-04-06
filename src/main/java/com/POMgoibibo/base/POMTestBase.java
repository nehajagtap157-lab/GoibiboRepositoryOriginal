package com.POMgoibibo.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Factory.DriverFactory;
import Factory.DriverFactory.*;

public class POMTestBase {
	
public  WebDriver driver;
 public Properties prop;
  
 	@BeforeMethod
 	public void setup() throws IOException, InterruptedException
 	{
 		//this.driver=ThrDriver;
	 prop=new Properties();
	 FileInputStream ip=new FileInputStream("src/main/resources/config.properties");
	 prop.load(ip);
	 DriverFactory df=new DriverFactory();
	// driver=df.initDriver(prop.getProperty("browser"));
	 
	 String browser = prop.getProperty("browser");
	 System.out.println(browser);
	 driver = df.initDriver(browser);
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	// Thread.sleep(3000);
	 driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 //Thread.sleep(3000);
	 // driver=df.initDriver(prop.getProperty("url"));
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 String urlname = prop.getProperty("url");
     driver.get(urlname); 
     System.out.println("URL is opened: " + urlname);
	  	 
 	}
 	
 	@AfterMethod
	public void tearDown()
	{
 		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.quit();
	}
}
