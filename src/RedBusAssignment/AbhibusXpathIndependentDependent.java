package RedBusAssignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbhibusXpathIndependentDependent {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/bus_search/Hyderabad/3/Bangalore/7/2026-04-06/O");
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[text()='View Buses']")).click();
		
		List<WebElement> productnames = driver.findElements(By.xpath("//span[@class='buses-availability']"));
		
		List<WebElement>  productprice = driver.findElements(By.xpath("//span[@class='text-neutral-800']"));
		
		//total number of buses on this route
		for(WebElement name :productnames )
			System.out.println(name.getText());
		
		for(WebElement price :productprice)
		System.out.println(price.getText());
		
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	

}
