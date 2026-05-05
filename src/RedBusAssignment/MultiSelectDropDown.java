package RedBusAssignment;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropDown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//open the demoapps
		
		driver.get("https://demoapps.qspiders.com/");
		
		//click on UI testing concepts
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		
	    //select dropdown
		
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		
		//on right click on mutiselect option
		driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
		
		//to handle multiselection
	
	   WebElement ele = driver.findElement(By.id("select-multiple-native"));
	    Thread.sleep(2000);
	     Select s1 = new Select(ele);
		    s1.selectByVisibleText("White Gold Plated Pr...");
		   s1.selectByVisibleText("Rain Jacket Women Wi...");
			   
			driver.findElement(By.xpath("//a[text()='Single Select']")).click();
		  // WebElement ele1 = driver.findElement(By.xpath("//a[text()='Disabled']")).click();
		    
		    //JavascriptExecutor js = (JavascriptExecutor)driver;
		   // js.executeScript("arguments[0].removeAttribute('disabled')",ele1);
		   
		  
	   
		
	}

}
