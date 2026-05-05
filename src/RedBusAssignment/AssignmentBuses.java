package RedBusAssignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentBuses {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.abhibus.com/");
		
		WebElement ele = driver.findElement(By.xpath("//h2[text()='Track Your Bus Live Location']"));
		
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(false)",ele);
	    
	    
	   // driver.findElement(By.xpath("//a[@href='https://www.abhibus.com/buses/10/Bangalore-Hyderabad']/../../../../..//a[text()='View Buses']")).click();
	    driver.navigate().to("https://www.abhibus.com/buses/10/Bangalore-Hyderabad");
	    
	   WebElement ele1 = driver.findElement(By.xpath("//span[text()='Bus Partner']"));
	    JavascriptExecutor js1 = (JavascriptExecutor) driver;
	    js1.executeScript("arguments[0].scrollIntoView(true)",ele1);
	    
	   
	    driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
	   // driver.findElement(By.xpath("//input[@type='text']")).click();
	    
	    List<WebElement> li = driver.findElements(By.xpath("//h5[text()='7 Hills Roadways']"));
	   
	    List<WebElement> print = driver.findElements(By.xpath("//h5[text()='7 Hills Roadways']/..//div[text()='Bharat Benz AC Sleeper (2 + 1)']/../..//span[text()='22:50']/../..//span[text()='08:30']"));
	 
	   for(WebElement we : print)
	   {
           System.out.println(we.getText());
	   }

}
}