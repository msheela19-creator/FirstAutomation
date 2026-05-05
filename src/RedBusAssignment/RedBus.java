package RedBusAssignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	
	
	// for maximize
	driver.manage().window().maximize();
	
	driver.get("https://www.redbus.com/");
	
	
	
	
	
	String sourcecode = driver.getPageSource();
	System.out.println(sourcecode);
	
	
	String url = driver.getCurrentUrl();
	System.out.println(url);
	
	//  for verification
	
	if(url.equals("https://www.redbus.com/"))
		System.out.println("Welcome page is displayed");
	else
		System.out.println("Welcome page is not displayd");
	
	// quit
	
	driver.quit();
	
	
}
}
