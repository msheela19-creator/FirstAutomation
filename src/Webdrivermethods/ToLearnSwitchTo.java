package Webdrivermethods;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchTo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/52");
		
		Thread.sleep(15000);
		
		driver.findElement(By.id("compare")).click();
		
		//for using switchTo to perform multiple actions in the windows in multiple websites
		
		Set<String> allWindIds = driver.getWindowHandles();
	    for(String id:allWindIds) {
	    	driver.switchTo().window(id);
	    	String url = driver.getCurrentUrl();
	    	if(url.equals("https://www.flipkart.com/"))
	    		driver.manage().window().maximize();
	    	else if(url.equals("https://www.amazon.in/"))
	    		driver.manage().window().minimize();
	    	else if(url.equals("https://www.ebay.com/"))
	    		driver.close();
	    	

	    }
		
		
	}

}
