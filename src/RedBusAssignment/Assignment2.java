package RedBusAssignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://shoppersstack.com/products_page/52");
	driver.manage().window().maximize();
	
	
	
	Thread.sleep(15000);
	driver.findElement(By.id("compare")).click();
	
	Set<String> allWinIds = driver.getWindowHandles();
	

	
	for(String id:allWinIds) {
		driver.switchTo().window(id);
		String url = driver.getCurrentUrl();
		if(url.equals("https://www.flipkart.com/")) 
			System.out.println("flipkat page is displayed");
		else if(url.equals("https://www.amazon.in/")) {
			Dimension size = driver.manage().window().getSize();
		
		System.out.println(size);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		
		}
		
	
		}
}
}
