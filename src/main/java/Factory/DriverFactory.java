package Factory;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

	public static ThreadLocal<WebDriver>ThrDriver=new ThreadLocal<>();
	
	public WebDriver initDriver(String browser)
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
			ThrDriver.set(new ChromeDriver());
		}else if(browser.equalsIgnoreCase("Firefox"))
		{
			ThrDriver.set(new FirefoxDriver());
		}else if(browser.equalsIgnoreCase("Edge"))
		{
			ThrDriver.set(new EdgeDriver());
		}else
		{
			throw new RuntimeException("Invalid Browser Name"+browser);
		}
		//return ThrDriver.get();
		return getDriver();
		//return ThrDriver;
		
	}

	public static WebDriver getDriver() {
		// TODO Auto-generated method stub
		return ThrDriver.get();
	}
}

