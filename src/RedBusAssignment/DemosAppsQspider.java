package RedBusAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemosAppsQspider {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		Thread.sleep(2000);
		
		driver.findElement(By.name("name")).sendKeys("sheela");
		driver.findElement(By.name("email")).sendKeys("sheela@gmail.com");
		driver.findElement(By.name("password")).sendKeys("sheela123");
		
		//driver.findElement(By.cssSelector("img[name='name']")).sendKeys("sheela");
		
		
		
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		
	}

}
